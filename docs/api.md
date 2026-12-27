# REST API

Base URL: `http://localhost:8080/fitness-booking-1.0-SNAPSHOT/api`

## Authentication
`POST /login` opens a session (cookie `JSESSIONID`) and returns a CSRF token.
Every `POST` / `DELETE` below must send it in the `X-CSRF-Token` header.

## Endpoints

| Method | Path | Who | Success | Errors |
|---|---|---|---|---|
| POST | `/login` | anyone | 200 `{"csrfToken":"..."}` | 400 no body, 401 bad credentials |
| GET | `/classes?date=YYYY-MM-DD` | logged in | 200 list (date optional) | 400 bad date, 401 |
| POST | `/classes/{id}/bookings` | MEMBER | 201 | 401, 403, 404, 409 refused |
| POST | `/classes/{id}/waitlist` | MEMBER | 201 | 401, 403, 404, 409 refused |
| DELETE | `/bookings/{id}` | MEMBER (owner) | 204 | 401, 403, 404 not yours, 409 refused |
| GET | `/classes/{id}/roster` | allowed staff | 200 list of names | 401, 403, 404 |

## Examples

Login body:

```json
{"email": "member@fitness.test", "password": "Member123!"}
```

Class item:

```json
{"id": 1, "title": "Zumba", "startsAt": "2026-12-29T18:00", "room": "Salle A",
 "instructor": "Coach name", "capacity": 15}
```