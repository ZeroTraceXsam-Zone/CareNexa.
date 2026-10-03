# API

Authentication: `/api/auth/login`, `/api/auth/register`
Users: `/api/users/me`
Doctors: `/api/doctors`, `/api/doctors/{id}/availability`
Appointments: `/api/appointments`
Records: `/api/medical-records`
Prescriptions: `/api/prescriptions`
Notifications: `/api/notifications`
Conversations: `/api/conversations`
Emergency: `/api/emergency`
Admin: `/api/admin/*`
WebSocket: `/ws`, application destination `/app/chat.send`, broker topic `/topic/conversation/{id}`.

Swagger/OpenAPI is available at `/swagger-ui.html` after the backend starts.
