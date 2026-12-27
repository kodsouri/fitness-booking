# Entity relationship diagram

```mermaid
erDiagram
    USERS ||--o| INSTRUCTORS : "is"
    USERS ||--o{ BOOKINGS : "makes"
    USERS ||--o{ WAITLIST_ENTRIES : "waits"
    ROOMS ||--o{ FITNESS_CLASSES : "hosts"
    INSTRUCTORS ||--o{ FITNESS_CLASSES : "teaches"
    FITNESS_CLASSES ||--o{ BOOKINGS : "has"
    FITNESS_CLASSES ||--o{ WAITLIST_ENTRIES : "has"
```

Unique constraints: `users.email`, `rooms.name`, `instructors.user_id`,
and `(member_id, class_id)` in `bookings` and `waitlist_entries`.