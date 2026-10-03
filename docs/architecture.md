# Architecture

React SPA -> REST/WebSocket -> Spring Boot -> Services -> JPA/Hibernate -> PostgreSQL.

Controllers remain thin; services own business operations; repositories own persistence. JWT security is applied before protected controllers. WebSocket/STOMP serves browser real-time features. The TCP server is an independent internal client/server channel invoked by emergency alert processing.
