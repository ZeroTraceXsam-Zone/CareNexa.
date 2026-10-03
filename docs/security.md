# Security

Passwords are BCrypt hashes. JWT access tokens authenticate REST requests. Role-based authorization is enforced in Spring Security and method security. CORS is restricted to the development frontend origins. Validation is server-side. The audit schema is designed to capture sensitive operations without storing passwords or JWT tokens. Medical-record APIs scope patient access through the authenticated user.
