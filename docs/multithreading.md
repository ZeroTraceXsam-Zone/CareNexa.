# Multithreading

CareNexa uses bounded `ThreadPoolTaskExecutor` instances for notification/background work and a fixed-size executor for TCP client handling. Appointment reminders run on a scheduled task and submit notification work asynchronously. This is application functionality rather than a demonstration-only Thread class.
