# Legacy Analysis

The supplied legacy project is a JavaFX/NetBeans Hospital Management System. It contains separate JavaFX/FXML flows for administrators, doctors and patients, with appointment forms, doctor/patient directories, medical record pages, checkout, and a basic chat window. It uses direct JDBC database access and stores credentials directly in the legacy database.

## Useful functionality preserved
- Role-oriented administrator, doctor and patient workflows.
- Appointment creation/editing and patient/doctor records.
- Doctor directory/profile concepts and patient directory concepts.
- Medical record viewing.
- Basic chat concept.
- Existing visual language and healthcare-oriented navigation ideas.

## Problems addressed in rebuild
- JavaFX was replaced as the primary UI by React/TypeScript.
- Direct JDBC access was replaced by Spring Data JPA repositories and services.
- Plaintext credential handling was replaced with BCrypt + JWT.
- Backend authorization is enforced independently of frontend visibility.
- Database initialization is handled by Flyway migrations.
- REST DTO-oriented APIs and centralized error handling replace UI-bound data access.
- Real WebSocket chat and TCP internal alert networking were added.
- Bounded thread pools and scheduled background processing were added.
- Appointment slot uniqueness is enforced by the database to protect against concurrent double booking.
