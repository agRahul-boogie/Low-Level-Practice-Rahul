# Real-Time Updates

[← System Design Revision Sheet](system-design-revision.md)

**Running example – A live football scoreboard**

A scoring service records each goal. The application server makes those updates available to
fans watching in a browser. We’ll compare how quickly each approach displays a goal and how
much work it does between goals.

## Two Hops in a Real-Time Update

Number the hops from the client’s perspective.

1. **Client ↔ Server** – How does the client receive updates from the server?
2. **Server ↔ Update source** – How does the server learn about a change?

When a team scores, the update travels in the reverse order. The scoring service sends the
new score to the application server (Hop 2), which delivers it to the browser (Hop 1).

## Hop 1 – Client ↔ Server

### Choosing a real-time delivery method

For application updates, assume the server already has the data. Start with short polling
if a delay of a few seconds is acceptable. Otherwise, consider how often updates arrive
and which side needs to send them.

| Requirement | Start with | Why |
|---|---|---|
| A delay is acceptable, as on a dashboard | [Short polling](#1-short-polling) | Simple HTTP requests at a fixed interval. |
| A rare event needs prompt delivery, such as payment confirmation | [Long polling](#2-long-polling) | Hold a request open until the event or timeout. |
| Frequent updates flow mainly to the client, as with live scores | [SSE](#3-server-sent-events-sse) | Stream many events over one HTTP response. |
| Both sides send frequent messages, as in a collaborative editor | [WebSocket](#4-websocket) | Either side can send immediately over one open connection. |
| Interactive audio or video, as in a call | [WebRTC](#5-webrtc) | Handles low-latency media and adapts to network conditions. |

### OSI Model – Three Layers to Remember

- **Network (L3) – Where should the packet go?** IP adds a header to a TCP segment or UDP
  datagram to form an IP packet. Routers use the destination IP address to forward the packet
  from one network to the next.
  - **Best-effort delivery** – Packets can be lost, duplicated, or arrive out of order.
  - **Segmentation vs. encapsulation** – TCP splits a byte stream into segments. IP wraps each
    segment in a packet.
- **Transport (L4) – How does data reach the right application?** Ports help the OS deliver
  data to the right socket. Two common transport protocols are TCP and UDP.
  - **TCP (connection-oriented)** – A three-way handshake establishes the connection before
    normal data transfer. TCP retransmits lost data and delivers bytes to the application in
    order, without duplicates. If the connection fails, some data may never reach the receiver.
    - **Cost** – The handshake typically adds one round trip. Each connection needs memory for
      state and buffers. Acknowledgements and retransmissions use additional bandwidth.
    - **Live scoreboard** – A missing segment can delay newer scores because TCP must deliver
      earlier bytes first.
  - **UDP (connectionless)** – Send a datagram to a destination IP address and port without a
    transport handshake. UDP does not guarantee delivery, ordering, or duplicate suppression.
    - **Live scoreboard** – If each update contains the full score and a sequence number, the
      app can display the latest score immediately and ignore older or duplicate updates.
- **Application (L7) – How do applications communicate?** Application protocols define the
  messages that clients and servers exchange. The underlying transport depends on the protocol.
  - **DNS** – Looks up records such as the IP address of the scoreboard server. Traditional DNS
    usually uses UDP and can retry over TCP if a response is truncated.
  - **HTTP** – A browser can request the current score. HTTP/1.1 and HTTP/2 typically use TCP.
    HTTP/3 uses QUIC over UDP.
  - **WebSocket** – Both sides can send messages over a persistent connection, typically over
    TCP. The server can push each score change without waiting for a new browser request.
  - **WebRTC** – A collection of APIs and protocols for real-time audio, video, and data between
    peers. Media usually travels over UDP. If UDP is blocked, a client can connect to a TURN
    relay over TCP or TLS over TCP.

**Interview takeaway** – A TCP acknowledgement confirms receipt of bytes at the receiving TCP
stack. If the server needs to know the app processed a score update, have the app acknowledge
the update ID after processing it.

### How an HTTP/1.1 Request Travels over TCP

For a new connection, the client sends `SYN`, the server replies with `SYN-ACK`, and the client
sends `ACK`. This completes the **TCP three-way handshake**. For HTTPS, the peers also negotiate
TLS. The browser then sends `GET /score`, and the server replies with `200 OK` and the current
score. TCP carries the bytes in both directions inside IP packets. **HTTP/1.1 reuses the connection
by default**, so the next score request can skip the handshake. When the connection closes
gracefully, each side sends a `FIN` when it finishes sending and acknowledges the other side’s
`FIN` with an `ACK`.

### L4 vs. L7 Load Balancing

A browser sends `GET /users` and then `GET /orders` over **one persistent HTTP/1.1 TCP connection**.

- **L4 (transport)** – Picks a backend for the TCP connection using information such as IP
  addresses and ports. Both requests reach the same backend because L4 ignores HTTP paths.
- **L7 (application)** – Reads each HTTP request. It can send `/users` to the User Service and
  `/orders` to the Order Service over separate backend connections while the browser keeps
  its original connection to the load balancer.

**Interview tip – Choosing a load balancer for real-time updates**

- **WebSockets** – L4 is a simple, low-overhead choice when you only need to route connections.
  A WebSocket-compatible L7 balancer can route the initial HTTP upgrade by path or headers.
  Either way, the connection typically stays with one backend until it closes.
- **Long polling** – After each response or timeout, the client sends a new HTTP request.
  L7 can route each poll independently, even when the client reuses its TCP connection.

### 1. Short Polling

The client sends an HTTP request at a fixed interval. The server responds immediately with
the latest data or indicates that nothing has changed.

**Example** – A scoreboard calls `GET /score` every 5 seconds. If a team scores just after
a poll, the browser waits almost 5 seconds before it asks again.

**Trade-offs**

- **Simple to implement** – Uses ordinary HTTP requests. The server does not need to hold
  a request open while waiting for an update.
- **Wasted work** – When updates are infrequent, most polls return no new information but
  still consume bandwidth, server capacity, and client battery.
- **Freshness vs. load** – With 10,000 active clients polling every 5 seconds, the server
  handles 2,000 requests per second on average. Polling every second cuts the maximum polling
  delay to 1 second but raises the load to 10,000 requests per second.
- **Intermediate updates can be missed** – If the endpoint returns only the latest state,
  the client can miss changes between polls. To capture every change, request all events
  since the last seen event ID.

**Good fit** – Dashboards where a few seconds of delay are acceptable and only the latest
value matters.

### 2. Long Polling

The client sends an HTTP request. The server holds it open until an update arrives or the
wait times out. It then returns the update or a no-change response such as `204 No Content`.
The client immediately sends another request after either response. **The timeout limits how
long the server waits for an update. It adds no fixed delay between polls.**

**Example** – The scoreboard requests `GET /goals?after=42` with a 30-second wait limit.
If goal 43 arrives after 2 seconds, the server responds immediately. The browser then requests
`GET /goals?after=43`. If no goal arrives within 30 seconds, it repeats the request with the
same ID.

**Trade-offs**

- **Low delay and fewer idle requests** – The server can respond as soon as an update arrives.
  During a quiet minute, a 30-second wait means about 2 requests per client instead of 12
  with 5-second short polling.
- **Open requests consume resources** – With 10,000 clients waiting, the server and load
  balancer must handle roughly 10,000 concurrent requests.
- **Existing HTTP infrastructure** – Long polling works with ordinary HTTP clients, proxies,
  gateways and load balancers. Check the request and idle timeouts at every hop.
- **Browser connection limits** – With HTTP/1.1, browsers commonly allow about six parallel
  connections per origin. If six long polls occupy all six, another API request to that origin
  may queue. HTTP/2 lets requests share one connection using separate streams, subject to a
  concurrent stream limit.
- **Frequent updates increase overhead and delay** – Even with TCP reuse, each response ends
  the poll. If another event arrives before the next request reaches the server, it must wait
  for that request. The server can batch pending events in one response. For a steady stream
  of updates, SSE or WebSockets avoid this gap.
- **Events can arrive between requests** – If every event matters, retain recent events and
  use the client’s last seen ID to replay any it missed.

**Choosing the wait limit** – Start with 15–30 seconds as an example range. Leave enough time
for the response to reach the client before the shortest applicable timeout expires. If the
server waits 60 seconds but the load balancer closes idle connections after 30 seconds, a
quiet poll gets cut off. A 25-second server wait leaves 5 seconds of margin in this example.

**Good fit** – Infrequent updates that should appear promptly, such as order status changes.

**Example – Payment confirmation**  
After submitting a payment, the checkout page shows “Processing” and long-polls
`GET /payments/{id}/status`. The server responds as soon as it learns the outcome. The page
shows success only on `SUCCEEDED` and an error on `FAILED`. If the poll times out, the page
keeps showing “Processing” and checks the same payment ID again without resubmitting the payment.

Long polling fits because the client needs one prompt notification after an unpredictable wait.

### 3. Server-Sent Events (SSE)

**One HTTP request, one streaming response, many events.** The browser opens a GET request
using `EventSource`. The server keeps writing events to the same response. Long polling
ends the response after each batch and requires a new request.

**Example** – The browser requests `/matches/42/events`. The URL selects match 42. The server
associates the open response with that match and writes each score change to it. A live
subscription needs no permanent client record. The browser can send separate HTTP requests
to change preferences.

**What goes over the wire?** The response header is `Content-Type: text/event-stream`.
A blank line ends each UTF-8 event. Here are two events in the same response.

```text
id: 17
event: score
data: 1-0

id: 18
event: score
data: 1-1

```

HTTP/1.1 may use `Transfer-Encoding: chunked` to stream a body of unknown length. A chunk
can contain part of an event or several events. HTTP/2 uses DATA frames and omits that header.

**Java example – Spring Boot with WebFlux**

With `spring-boot-starter-webflux`, place this controller in the application package.
The timer simulates a score feed for each subscriber. A real endpoint would subscribe to
the match’s live feed instead. Spring MVC’s equivalent is `SseEmitter`.

```java
import java.time.Duration;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
class ScoreController {
    @GetMapping(value = "/matches/42/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> scores() {
        return Flux.just("1-0", "1-1")
            .delayElements(Duration.ofSeconds(2))
            .index()
            .map(item -> ServerSentEvent.builder(item.getT2())
                .id(Long.toString(17 + item.getT1()))
                .event("score")
                .build());
    }
}
```

Run this in a browser on the same origin. Close the demo after two events so the browser
doesn’t reconnect and repeat the simulated feed.

```javascript
const feed = new EventSource("/matches/42/events");
feed.addEventListener("score", event => {
  console.log(event.data);
  if (event.lastEventId === "18") feed.close();
});
```

**Trade-offs**

- **Low overhead** – One response avoids repeated HTTP requests and gaps between polls.
  Long polling can also reuse TCP connections.
- **Automatic reconnection** – Modern browsers support `EventSource`, which retries after
  transient disconnects. Recovering missed events requires server support (see below).
- **One-way, text only** – Clients need a separate request to send data back.
- **Streaming infrastructure** – The server must flush events and every proxy and load
  balancer must forward them promptly. Buffering can hold events until a buffer fills or the
  response ends. Disable buffering for this route and test delivery through the full path.
- **Stream lifetime** – SSE has no fixed 30–60 second lifetime. Check idle and total request
  timeouts separately. Comment heartbeats can keep an idle stream open, but a hard duration
  limit still ends it.
- **Concurrency** – HTTP/1.1 streams share the browser’s usual limit of roughly six connections
  per origin across tabs. HTTP/2 multiplexes streams, subject to a concurrent stream limit.

**Why monitoring is different** – A stream can stay open for 30 minutes while each event
arrives in 50 ms. A completion-based access log may show nothing until disconnect, then report
a 30-minute request. Track active streams, time to first event, event delivery lag and
reconnects separately. Heartbeats help distinguish a quiet feed from a stalled connection.

**When to choose SSE** – For frequent server-to-browser updates such as live dashboards,
notifications or progress reports, one HTTP stream avoids a new poll after each batch.
There’s no polling interval to tune. In chat, the client can send messages via HTTP POST
and receive messages over SSE. Consider WebSockets for frequent traffic in both directions.

**Recovering missed events** – Give each event an ID and retain an ordered history. If the
browser received `id: 17` before disconnecting, the same `EventSource` sends `Last-Event-ID: 17`
on automatic reconnect. The server replays events 18 onward and continues with live events
without a gap. If the history has expired, refresh the current state from a snapshot.
The demo above omits replay.

**What if the browser reconnects to Server B instead of Server A?** – Store events in a shared
Redis Stream per match. Server A uses each Redis Stream ID as the SSE event ID. Server B reads
the same stream with `XREAD` starting after the browser’s `Last-Event-ID`. It keeps reading
from the last ID sent, blocking for new events once caught up. Redis Pub/Sub alone cannot
replay missed events because it keeps no history.

**What if the client returns after 3 days but Redis retains only 24 hours?**

Choose what to recover based on what the client needs.

| Client needs | Example | On reconnect |
|---|---|---|
| Every missed event | Chat messages | Fetch all messages after the last received ID from the database, then resume live delivery. |
| Only the latest state | Current match score or order status | Fetch a snapshot and its event ID, then stream newer updates. |
| Neither | Typing indicators | Skip stale events and listen for new ones. |

- **Sticky sessions** – Routing back to Server A helps only if it is available and still
  holds the missing events. Affinity cannot restore expired history or survive loss of
  the server’s in-memory data.

[SSE specification](https://html.spec.whatwg.org/multipage/server-sent-events.html) · [NGINX proxy buffering](https://nginx.org/en/docs/http/ngx_http_proxy_module.html#proxy_buffering) ·

[MDN SSE guide](https://developer.mozilla.org/en-US/docs/Web/API/Server-sent_events/Using_server-sent_events) · [Spring WebFlux return types](https://docs.spring.io/spring-framework/reference/web/webflux/controller/ann-methods/return-types.html)

### 4. WebSocket

**Good fit** – Frequent, two-way updates such as chat or collaborative editing. Either side
can send a message at any time, even while the other side is sending one (full duplex).

**What changes during an HTTP/1.1 upgrade?** TCP (L4) delivers an ordered stream of bytes.
The application protocol (L7) tells both sides how to interpret those bytes. In the classic
WebSocket handshake, the client and server use HTTP/1.1 to agree on a switch.

```text
Client                                      Server
  |------ TCP connection established ---------|
  |------ GET /chat, Upgrade: websocket ----->|  HTTP/1.1
  |<----- 101 Switching Protocols ------------|
  |                                           |  Same TCP connection
  |------ WebSocket message: "Hello" -------->|
  |<----- WebSocket message: "Sam joined" ----|
  |<----- WebSocket message: "Sam is typing" -|
```

After the 101 response, both sides read and write **WebSocket frames** on that connection.
Frames describe the type and length of the data so the receiver can identify each message.
There is no second TCP handshake or HTTP request per message. The diagram omits other
handshake headers and the TLS setup used by `wss://`.

**Compare with SSE** – SSE keeps an HTTP response open for server-to-client events.
WebSocket switches the application protocol so both sides can send messages independently.

**Why can’t a webpage just use TCP?** Ordinary browser JavaScript has no raw TCP socket API.
TCP also preserves byte order but has no message boundaries. If the sender writes `Hi` and
`Bye`, the receiver might read `HiBye` at once. WebSocket framing lets the browser deliver
two distinct messages when the sender uses two WebSocket sends.

- **Security** – For `wss://` over TCP, TLS performs its own handshake before the HTTP upgrade.
- **Routing and limits** – A gateway can route the upgrade by path and limit connection
  attempts. TCP-level controls can also limit connections per IP. To limit chat messages
  after the upgrade, the application or a WebSocket-aware gateway must count messages.

#### WebSocket trade-offs and scaling

- **Advantages** – Modern browsers support full-duplex messaging. After setup, small frames
  avoid repeated HTTP headers and request cycles. Either side can send immediately, which
  helps keep latency low for frequent two-way updates.
- **Infrastructure** – L4 can route TCP connections directly. WebSocket-aware L7 balancers
  such as [AWS ALB](https://docs.aws.amazon.com/elasticloadbalancing/latest/application/load-balancer-listeners.html#websockets)
  can route the upgrade by path or headers. Check proxy support and idle timeouts end to end.
  Use heartbeats to detect broken connections.
- **Load balancing** – The balancer chooses a backend when the connection opens. Subsequent
  frames follow the same connection automatically. No sticky-session cookie is needed for
  that socket. A reconnect can land on another server.
- **Scaling out** – If A has 10,000 connections and B starts empty, B can take new connections
  immediately. Existing sockets stay on A. Track active connections, message rate and memory
  per server.
- **Least connections** – Route each new connection to the healthy server with the fewest
  active connections. This helps spread connections, but a few busy clients can still create
  a hotspot. Compare message rates and CPU usage across servers to catch uneven load.

**Deployments** – Start replacement pods and wait until they are ready. Stop routing new
connections to retiring pods. Choose how to handle existing sockets.

1. **Graceful draining** – Let sessions finish naturally up to a deadline. Close remaining
   sockets in batches to spread out reconnects.
2. **Immediate restart** – Close old sockets once replacements are ready. This is faster but
   can trigger a surge of reconnects and interrupt more users at once.

**Recovery** – The client initiates reconnection. Browser WebSocket clients need application
code to retry with exponential backoff and jitter, authenticate again and restore subscriptions.
Send the last processed event ID for replay, or fetch a fresh snapshot if only current state
matters.

**Dedicated WebSocket gateway** – Terminate sockets at a service that manages sessions,
heartbeats and message delivery. Business services can remain stateless with respect to
connections and deploy independently. Updating the scoring service then leaves browser
connections intact. The gateway itself still needs draining during its own deployments.
Keep per-message work small. For example, let the scoring service calculate standings and
send the result to the gateway for delivery. Each service can then scale independently.

```text
Browser ↔ Load balancer ↔ WebSocket gateway ↔ Message broker ↔ Business services
```

#### Java example – Spring Boot WebSocket echo server

Create a Spring Boot 3.5 Maven project with Java 17+ and the **WebSocket** dependency
(`spring-boot-starter-websocket`). Use this as the application class in
`src/main/java/demo/EchoServer.java`. This example uses Spring MVC.

```java
package demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.socket.*;
import org.springframework.web.socket.config.annotation.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@SpringBootApplication
@EnableWebSocket
public class EchoServer implements WebSocketConfigurer {
    public static void main(String[] args) {
        SpringApplication.run(EchoServer.class, args);
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(new EchoHandler(), "/echo");
    }

    static class EchoHandler extends TextWebSocketHandler {
        @Override
        protected void handleTextMessage(WebSocketSession session, TextMessage message)
                throws Exception {
            session.sendMessage(new TextMessage("Echo: " + message.getPayload()));
        }
    }
}
```

Run `mvn spring-boot:run`. Spring handles the HTTP upgrade at `/echo`. Each incoming text
message triggers `handleTextMessage`. The `session` identifies the connected client, so
`sendMessage` replies only to that client.

**Try it** – Open `http://localhost:8080/` and run this in the browser console. A 404 at
`/` is expected because the application only serves `/echo`.

```javascript
const socket = new WebSocket("ws://localhost:8080/echo");
socket.onopen = () => {
  socket.send("Hello");
  socket.send("Again");
};
socket.onmessage = event => console.log(event.data);
```

The console prints `Echo: Hello` and `Echo: Again` over the same connection.
Run `socket.close()` when finished.

#### Server-initiated updates with WebSocketSession

The echo handler gets a session with each incoming message. To push an update independently,
keep a reference to each live session in server memory. Register it on connect, send through
it when an event arrives, and remove it on disconnect.

Add `UpdateHandler.java` alongside `EchoServer.java` and restart the app. The new endpoint
broadcasts a simulated update every three seconds. In a real scoreboard, replace
`simulateUpdate()` with a scoring event listener that calls `broadcast(update)`.

```java
package demo;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.socket.*;
import org.springframework.web.socket.config.annotation.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Configuration
@EnableScheduling
public class UpdateHandler extends TextWebSocketHandler implements WebSocketConfigurer {
    private final ConcurrentMap<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    private int sequence;

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(this, "/updates");
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.put(session.getId(), session);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sessions.remove(session.getId());
    }

    @Scheduled(fixedDelay = 3000)
    public void simulateUpdate() {
        broadcast("Update " + ++sequence);
    }

    public void broadcast(String update) {
        sessions.forEach((id, session) -> {
            try {
                synchronized (session) {
                    if (session.isOpen()) session.sendMessage(new TextMessage(update));
                }
            } catch (IOException | IllegalStateException ex) {
                sessions.remove(id, session);
                try { session.close(); } catch (IOException ignored) {}
            }
        });
    }
}
```

Open two tabs on the same local origin as before. Run this in each console.

```javascript
const updates = new WebSocket("ws://localhost:8080/updates");
updates.onmessage = event => console.log(event.data);
```

Both tabs receive updates without calling `send()`. Run `updates.close()` in one tab.
The other keeps receiving updates.

- **Targeted delivery** – The demo sends to everyone. For private notifications, map each
  authenticated user ID to their active sessions, allowing multiple tabs or devices.
- **Multiple servers** – Each live session belongs to the server that accepted it. Route
  events to that server through a broker. Redis can store routing metadata, but another
  server cannot use a serialized session to write to the original socket.
- **Slow clients** – This demo sends sequentially. At scale, use bounded per-client queues
  so one slow connection cannot delay the rest.

### 5. WebRTC

WebRTC supports interactive audio, video and optional data channels for peer collaboration.
A call can use separate paths for setup and media.

- **Signaling** – The app uses a server, often over WebSocket, to exchange session descriptions
  and possible network addresses between participants.
- **Media** – For a one-to-one call, peers can exchange audio and video directly. If a direct
  path fails, a TURN server can relay traffic. Group calls often use a media server called a
  selective forwarding unit (SFU) to forward streams to participants.
