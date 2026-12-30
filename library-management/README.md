# Library Management System with JWT (Spring Boot + MySQL)

## Run
1. JDK 17+, Maven 3.9+, MySQL running.
2. Put your MySQL password in `src/main/resources/application.properties`.
3. (Optional) run `sql/library.sql` in MySQL. If you skip it, tables + default admin are auto-created.
4. `mvn spring-boot:run`  ->  http://localhost:8080

Default admin: admin@library.com / Admin@123

## Endpoints
| Method | Endpoint | Access |
|---|---|---|
| POST | /api/auth/register | Public (creates MEMBER) |
| POST | /api/auth/login | Public |
| GET | /api/books , /api/books/{id} | Any logged-in user |
| POST | /api/books | ADMIN |
| PUT | /api/books/{id} | ADMIN |
| DELETE | /api/books/{id} | ADMIN |
| POST | /api/borrowings/{bookId} | MEMBER (borrow) |
| PATCH | /api/borrowings/{id}/return | MEMBER (own borrowing) |
| GET | /api/borrowings/my | MEMBER |

Send the token as header: `Authorization: Bearer <accessToken>`

## Status codes
201 created | 200 ok | 204 deleted | 400 validation | 401 missing/invalid/expired token or bad login
403 wrong role | 404 not found | 409 duplicate email, duplicate active borrowing, no copies left
