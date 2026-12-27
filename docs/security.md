# Security

## Authentication
- Passwords are hashed with BCrypt (cost 12).
- The session id changes at login (protection against session fixation).
- Logout invalidates the session. Sessions expire after 30 minutes.

## Authorisation
- `AuthFilter` requires a logged-in user for all web pages except `/login` and `/css/`.
- `/rooms` and `/admin/*` are restricted to ADMIN (403 otherwise).
- REST resources under `/api` do their own checks: 401 when not logged in, 403 when not allowed.
- Cancelling another member's booking through the API returns 404.

## CSRF
- Every web POST must carry the session CSRF token, otherwise 403.
- State-changing REST calls require the token returned at login.

## Session cookie
- `HttpOnly` always, `Secure` in the `prod` profile.
- Session tracking by cookie only (no session id in URLs).

## Data and secrets
- REST responses use DTOs, so entities and password hashes are not exposed.
- Queries use JPQL named parameters.
- Database credentials and the seed password come from environment variables.

## Error handling
- HTTP errors 400, 403, 404, 405 and 500 go to a common error page.