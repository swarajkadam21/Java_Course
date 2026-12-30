# Employee Management System with JWT (Spring Boot + MySQL)

## Run
1. JDK 17+, Maven 3.9+, MySQL running.
2. Put your MySQL password in `src/main/resources/application.properties` (database: `employee_db`).
3. `mvn spring-boot:run`  ->  http://localhost:8080
   (tables + default ADMIN and HR accounts are created automatically; SQL file is provided separately)

Default logins:
- ADMIN: admin@company.com / Admin@123
- HR:    hr@company.com    / Hr@12345

## Endpoints
| Method | Endpoint | Access |
|---|---|---|
| POST | /api/auth/register | Public (creates an EMPLOYEE account) |
| POST | /api/auth/login | Public |
| POST | /api/employees | ADMIN / HR |
| GET | /api/employees | ADMIN / HR |
| GET | /api/employees/{id} | ADMIN / HR |
| PUT | /api/employees/{id} | ADMIN / HR |
| PATCH | /api/employees/{id}/deactivate | ADMIN / HR |
| GET | /api/employees/me | EMPLOYEE |

Send the token as header: `Authorization: Bearer <accessToken>`

## How an employee sees their profile
1. HR creates the employee record (POST /api/employees) with the employee's email.
2. The employee registers with that same email and logs in.
3. GET /api/employees/me returns the record that matches their email.

## Status codes
201 created | 200 ok | 400 validation (e.g. negative salary) | 401 missing/invalid/expired token or bad login
403 wrong role | 404 not found | 409 duplicate employee code or email
