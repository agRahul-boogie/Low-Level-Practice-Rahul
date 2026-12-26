# Real-Time Updates

[← System Design Revision Sheet](system-design-revision.md)

## Two Hops in a Real-Time Update

Number the hops from the client’s perspective.

1. **Client ↔ Server** – How does the browser get the latest score from the application server?
2. **Server ↔ Update source** – How does the application server learn that the score changed?

When a team scores, the update travels in the reverse order. The scoring service sends the
new score to the application server (Hop 2), which delivers it to the browser (Hop 1).

## Hop 1 – Client ↔ Server

The solutions below cover only Hop 1. We assume the server already has the latest update.

### OSI Model – Three Layers to Remember

Imagine a live scoreboard. The server sends the new score to your browser as soon as a team scores.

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
