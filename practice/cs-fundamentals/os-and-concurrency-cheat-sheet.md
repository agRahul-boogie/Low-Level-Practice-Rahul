# OS and concurrency cheat sheet

Safe Security · SDE-3 · Round 1 revision

**Two-minute review** — Explain what a thread owns, what the scheduler saves, and what happens while an order waits for payment. Then calculate the critical path and the number of requests in flight.

## 1. Processes and threads

| Property | Process | Thread |
| --- | --- | --- |
| Role | Resource and isolation boundary for a running program | One execution path within a process |
| Memory | Own virtual address space by default | Shares process code and heap |
| Execution state | Contains one or more threads | Own stack, instruction position and registers |
| Communication | Pipes, sockets, messages, shared mappings or signals | Shared objects or messages |
| Switching | Changing address spaces can add translation costs | Same-process switches usually reuse the address space |
| Failure | Usually isolated from other processes | Fatal native errors or resource exhaustion may affect the entire process |

**Three application replicas** have three separate heaps if each runs its own JVM. A static counter or an in-process lock cannot enforce an inventory limit across replicas. Use a shared authority such as a database with an atomic conditional update.

## 2. Memory and object lifetime

A typical process maps executable code, initialized native data, zero-initialized data (BSS), shared libraries, dynamic allocations and thread stacks. Virtual addresses are local to the process. Two processes can map the same virtual address to different physical frames.

### Employee example

```java
class Employee {
    static String company = "Safe Security";
    int employeeId;
    String name;

    int calculateSalary() {
        int bonus = 20_000;
        Employee manager = new Employee();
        return 100_000 + bonus;
    }
}
```

| Item | Where it lives in the conceptual JVM model |
| --- | --- |
| Method call | A per-thread frame with local slots, operand stack and return information |
| `this`, `bonus`, local `manager` reference | Current invocation's frame |
| Manager instance | Heap, if the compiler materializes the object |
| `employeeId` and `name` reference | Inside each Employee instance |
| `company` | One static field per loaded class, associated with its heap class mirror in HotSpot |
| String literal | Interned String object on the heap |
| Class and method metadata | Metaspace in HotSpot |

A primitive can be an object field. A local reference can point to shared mutable data. Two requests may have separate local variables pointing to the same service instance.

**On return**, the frame disappears. The manager is eligible for collection once no live path reaches it. Returning the reference or storing it in a reachable collection can extend its lifetime. The JIT may eliminate this unused allocation entirely.

### Garbage collection and failure modes

- Tracing collectors follow live references from roots such as stacks, registers and reachable classes. An isolated cycle can be collected.
- In a typical generational collector, short-lived objects start in young space. Survivors may eventually move to old space. Layout varies by collector.
- A thread-local allocation buffer (TLAB) speeds allocation inside the shared heap. Objects allocated there can still be shared.
- **Shallow size** measures an object itself. **Retained size** measures memory that could be reclaimed if that object became unreachable.
- A growing live set after comparable collections warrants investigation. Check unbounded caches, queues, listeners and thread-local values. Follow paths to GC roots in a heap dump.

| Symptom | Investigate |
| --- | --- |
| Stack overflow | Deep recursion, cyclic traversal, large frames, platform stack size (`-Xss`) |
| Heap exhaustion | Retained objects, allocation volume, heap capacity (`-Xms` initial, `-Xmx` maximum) |
| Metaspace exhaustion | Class creation and class loader retention |
| Unable to create native thread | Thread count, OS limits and native memory |
| Container killed with 50% heap used | Resident heap, native stacks, direct buffers, code cache, metadata, GC overhead and container limit |

## 3. Context switching

```text
Ready --scheduled--> Running --blocks on I/O--> Waiting
  ^                    |                           |
  +---- preempted -----+                           |
  +--------------------- I/O ready ----------------+
```

When a thread blocks or is preempted, the kernel saves the execution state needed to resume it, selects a runnable thread and restores that thread's state. The instruction pointer identifies where to resume. The stack pointer identifies the stack position. Registers and flags preserve intermediate work. Existing stacks and heaps stay in memory.

| Event | Example | What changes |
| --- | --- | --- |
| Voluntary switch | Blocking database read or lock wait | Current thread gives up CPU |
| Involuntary switch | Scheduler preempts a busy calculation | Thread can remain runnable |
| Mode switch | System call reads already buffered data | Privilege level changes, same thread may continue |

**Ready vs blocked** — With four cores and 100 threads, 96 runnable threads waiting for CPU indicate contention. If 96 are asleep waiting for the database, investigate downstream latency and pool occupancy.

### Why switches cost time

- Direct work includes register save/restore, scheduling and possibly switching address spaces.
- Indirect costs include lost cache locality, translation misses and migration to a different core.
- The MMU translates virtual pages to physical frames using page tables. The TLB caches translations. CPU data caches hold memory contents. A TLB miss can require a page-table walk even if the page is resident.
- ASIDs or PCIDs can preserve translations for different address spaces. A switch does not always flush the TLB or CPU caches.

## 4. Four distinctions to explain aloud

| Concept | Key question | Example |
| --- | --- | --- |
| Concurrency | Can tasks make progress over overlapping periods? | Inventory and delivery requests are both in flight |
| Parallelism | Can computations execute at the same instant? | Two cores compute discounts and shipping costs |
| Synchronous | Does the caller get the outcome before proceeding past the call? | A method returns the inventory result |
| Asynchronous | Can the caller observe completion later? | A future represents pending inventory data |
| Blocking | Must the calling thread wait? | A socket read sleeps until data arrives |
| Non-blocking | Can an operation return immediately when unable to progress? | A socket read reports EAGAIN |
| Multithreading | Who executes the tasks? | A pool of request workers |
| Event-driven | What triggers the next piece of work? | A ready socket triggers a handler |

### Common combinations

| API and implementation | What waits? |
| --- | --- |
| Synchronous blocking HTTP | Calling worker waits for response |
| Async submission of blocking JDBC | Caller can continue, executor worker waits |
| Synchronous non-blocking read | Caller immediately receives bytes or a status |
| Async event-driven HTTP | Pending state lives in continuations or futures, no dedicated waiting thread per socket |

**Future trap** — Starting inventory and immediately joining it before starting delivery serializes the calls. Start both first, then combine. Joining still occupies the caller if the result is pending.

## 5. Event loops and runtime choices

```text
Receive order A -> start network I/O -> save continuation
Receive order B -> start network I/O -> save continuation
B becomes ready -> resume B
A becomes ready -> resume A
```

- Blocking workers preserve request state in frames and referenced objects. Event-driven systems keep pending state in callbacks, promises or continuations. Both consume memory.
- Repeatedly checking an empty socket wastes CPU. Linux epoll maintains registrations and reports ready descriptors. Use `epoll_create1`, `epoll_ctl` and `epoll_wait`. Traditional select/poll typically scan the monitored set.
- **Why can epoll_wait block?** One loop can sleep until any monitored socket is ready. Individual non-blocking reads prevent one slow connection from stalling the loop.
- Multiple event-loop threads can run in parallel. Long CPU tasks on a loop delay callbacks, timers and even health checks.

| Runtime | Explain in one sentence |
| --- | --- |
| Node.js | Awaiting a pending Promise suspends the function. CPU-heavy JavaScript still blocks its loop. Use workers or separate processes for heavy computation. |
| Go | The runtime schedules goroutines across OS threads and can park them during supported I/O. |
| Java | Platform workers can block. Virtual threads can release carriers during supported waits. Netty uses event loops. |
| Python asyncio | Coroutines yield control at suspension points so the loop can run other ready work. |

## 6. Order service worked example

Assume independent inventory and delivery checks, payment after both succeed, and notification after confirmation. Ignore storage, scheduling and queue overhead for the calculation.

```text
Inventory 200 ms ---+
                    +--> Payment 500 ms --> Confirm order --> Customer
Delivery  300 ms ---+                             |
                                                  +--> Notify 100 ms
```

| Design | Customer wait | Reason |
| --- | ---: | --- |
| Sequential | 1,100 ms | 200 + 300 + 500 + 100 |
| Concurrent checks | 900 ms | max(200, 300) + 500 + 100 |
| Durable background notification | 800 ms | max(200, 300) + 500 |
| Non-blocking clients | About 800 ms unloaded | Fewer waiting workers can reduce queueing under load |
| Return 202 Accepted | Acknowledgement after durable acceptance | Customer checks final status later |

**Critical path** — Speeding inventory from 200 to 50 ms saves zero here. Delivery still takes 300 ms. Reducing delivery to 150 ms instead saves 100 ms because inventory then takes longer.

### Production follow-ups

| Failure | Response |
| --- | --- |
| Two customers see the last item | Atomically reserve stock and check affected rows. A single event loop can still interleave read and update across awaits. |
| Delivery fails after reservation | Release the reservation with a compensating action and retain expiry as a fallback |
| Payment times out after a possible charge | Reuse an idempotency key for the logical attempt and reconcile the outcome |
| Order commits but publication fails | Write the order and outbox event in one transaction. Retry publication and deduplicate consumption |
| Downstream capacity is exhausted | Bound concurrency, queues and retries. Apply deadlines, backpressure or load shedding |
| One concurrent check fails | Handle partial success. Promise.all rejection does not automatically cancel other work |

## 7. Capacity calculations

Use seconds throughout. These examples assume steady load and enough capacity elsewhere. Treat estimates as starting points for measurement.

| Estimate | Formula | Example |
| --- | --- | --- |
| Average requests in flight (Little's Law) | throughput × average latency | 1,000 RPS × 0.8 s = 800 |
| CPU throughput ceiling | available cores / CPU seconds per request | 8 / 0.02 = 400 RPS |
| Worker throughput ceiling | workers / average worker occupancy | 200 / 1.1 ≈ 182 RPS |
| DB pool throughput ceiling | connections / total connection-seconds per request | 30 / 0.1 = 300 RPS |
| Blocking worker count heuristic | cores × target utilization × (1 + wait / compute) | 8 × 0.8 × (1 + 90/10) = 64 |
| Direct switch overhead | switches per second × assumed cost | 100,000 × 2 µs = 0.2 CPU-seconds per second |
| Customer latency | queueing time + service time | 4.4 s queued + 1.1 s service = 5.5 s |

**CPU-bound** — Eight cores at 100 ms CPU per request give an ideal 80 RPS. More runnable threads can increase contention.

**I/O-bound** — With 10 ms CPU and 90 ms waiting, the same cores could provide 800 RPS at full utilization with about 80 in flight. Check downstream limits before increasing workers.

**Bottleneck drill** — At 500 incoming RPS with a 300 RPS database ceiling, backlog grows by roughly 200 requests per second until rejection or timeout. Adding workers alone cannot raise that ceiling.

## 8. Production diagnostics

| Observation | First checks |
| --- | --- |
| High CPU, high latency | Runnable count, CPU quotas, hot threads, involuntary switches and system CPU |
| Low CPU, high latency | Pool acquisition delay, blocked threads, slow queries, network waits and locks |
| Timeouts on unrelated endpoints | Event-loop delay, shared pool exhaustion, long GC pauses |
| Growing memory | Pending work, queue depth, live heap after GC, native allocations and container limits |

| Command | Readout |
| --- | --- |
| `vmstat 1` | r runnable, b uninterruptible sleep, cs switches/sec, us user CPU, sy kernel CPU, id idle, wa I/O wait |
| `pidstat -w 1` | cswch/s voluntary, nvcswch/s involuntary switches |
| `pidstat -wt -p <pid> 1` | Per-thread switch rates |
| `top -H -p <pid>` | Per-thread CPU on Linux |
| `jcmd <pid> Thread.print` | JVM thread dump |
| `jcmd <pid> GC.heap_info` | Heap summary |
| `jcmd <pid> GC.class_histogram` | Object counts and shallow sizes, potentially disruptive |
| `jcmd <pid> VM.native_memory summary` | Native allocation breakdown when tracking is enabled |

Compare switch rates against normal traffic, throughput and latency. A high count alone cannot diagnose a performance problem.

## 9. Final recall

1. **Can one core have a race?** Yes. Two updates can interleave between reading and writing the same value.
2. **Can a blocked worker exhaust capacity while using little CPU?** Yes. It still occupies a pool slot and may hold resources.
3. **Does a system call always switch threads?** No. The kernel can return directly to the same thread.
4. **Does async mean parallel?** No. One event loop can overlap multiple pending network requests.
5. **Can a local reference expose shared state?** Yes. The object it points to may be shared.
6. **Can a successful payment be retried safely after a timeout?** Only with a reliable deduplication or reconciliation strategy.
7. **What would you optimize first?** Measure queueing, identify the critical path and check the capacity of the slowest constrained resource.
