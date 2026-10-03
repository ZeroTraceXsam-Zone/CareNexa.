# Networking

Browser real-time communication uses STOMP over WebSocket at `/ws`. Internal healthcare alert communication uses a Java TCP `ServerSocket` on port 9090. Connected TCP clients are tracked in a thread-safe set. EmergencyAlert creation persists the alert and invokes the TCP broadcaster with an `EMERGENCY_ALERT` message. Socket lifecycle, timeouts, disconnect cleanup and bounded worker threads are implemented in `SocketServer`.
