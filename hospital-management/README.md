# Hospital Appointment Management System with JWT (Spring Boot + MySQL)

## Run
1. JDK 17+, Maven 3.9+, MySQL running.
2. Put your MySQL password in `src/main/resources/application.properties`.
3. (Optional) run `sql/hospital.sql` in MySQL. If you skip it, tables + default admin are auto-created.
4. `mvn spring-boot:run`  ->  http://localhost:8080

Default admin: admin@hospital.com / Admin@123

## Roles
- ADMIN   – seeded on first start; creates doctors (a DOCTOR login account is created with each doctor)
- DOCTOR  – created by ADMIN via `POST /api/doctors`
- PATIENT – public `POST /api/auth/register` always creates a PATIENT

## Endpoints
| Method | Endpoint | Access |
|---|---|---|
| POST | /api/auth/register | Public (creates PATIENT) |
| POST | /api/auth/login | Public |
| POST | /api/doctors | ADMIN |
| GET | /api/doctors | Authenticated (ADMIN sees all, others see active doctors) |
| POST | /api/appointments | PATIENT |
| GET | /api/appointments/my | PATIENT |
| PATCH | /api/appointments/{id}/cancel | Owning PATIENT |
| GET | /api/appointments/doctor/my | DOCTOR |
| PATCH | /api/appointments/{id}/complete | Assigned DOCTOR |

Send the token as header: `Authorization: Bearer <accessToken>`

## Sample bodies
Create doctor (ADMIN):
```json
{ "name": "Dr. Asha Rao", "specialization": "Cardiology", "consultationFee": 800,
  "active": true, "email": "asha@hospital.com", "password": "Doctor@123" }
```
Book appointment (PATIENT):
```json
{ "doctorId": 1, "appointmentDateTime": "2027-01-15T10:30:00", "reason": "Chest pain checkup" }
```

## Business rules
- Only future date/time can be booked.
- Inactive doctor cannot be booked (400).
- Doctor + date/time already BOOKED -> 409. A cancelled appointment frees the slot.
- Patient can view/cancel only own appointments; doctor can complete only own assigned appointments -> otherwise 403.
- Only a BOOKED appointment can be cancelled or completed (otherwise 409).

## Status codes
201 created | 200 ok | 400 validation / past date / inactive doctor | 401 missing/invalid/expired token or bad login
403 wrong role or not your appointment | 404 not found | 409 slot conflict, duplicate email, invalid status change
