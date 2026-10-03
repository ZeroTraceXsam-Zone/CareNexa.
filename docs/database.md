# Database

PostgreSQL is the single supported database. Flyway owns schema evolution. UUID primary keys, foreign keys, indexes, unique constraints and timestamp columns are used. Appointment uniqueness is enforced on doctor/date/start-time so two concurrent requests cannot create the same doctor slot.
