# Production checklist

- [x] Database credentials come from environment variables
- [x] PostgreSQL is used in production
- [x] Schema is validated, not updated (`db/schema.sql` + `validate`)
- [x] WAR deployed on a clean WildFly server
- [ ] Session cookie is HttpOnly and Secure (checked in the browser)
- [x] Logout invalidates the session
- [x] Passwords hashed with BCrypt, cost 10 or more
- [x] No stack trace shown to users
- [x] Test accounts documented; in production they use `FITNESS_SEED_PASSWORD`
- [x] Backup and restore steps written

## Backup
```
pg_dump -U fitness_app -h localhost -d fitness -F c -f fitness.backup
```

## Restore
```
pg_restore -U fitness_app -h localhost -d fitness --clean --if-exists fitness.backup
```
Stop the application before restoring. Never commit backup files.