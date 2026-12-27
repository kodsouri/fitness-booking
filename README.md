# FitClub - Fitness Class Booking

FitClub is a Jakarta EE 11 web application for booking fitness classes.
Members book a place, or join a waitlist when a class is full.
When a booking is cancelled, the first waiting member is promoted.
Instructors see the list of participants, and admins manage rooms, classes and instructors.
It runs on WildFly 42 with H2 in development and PostgreSQL in production.

## Roles
| Role | Can do |
|---|---|
| MEMBER | book, join a waitlist, cancel |
| INSTRUCTOR | see the roster of their classes |
| ADMIN | manage rooms, classes, instructors |

## Run in development (H2)
1. `mvnw.cmd clean package`
2. Deploy `target/fitness-booking-1.0-SNAPSHOT.war` to WildFly 42.
3. Open `http://localhost:8080/fitness-booking-1.0-SNAPSHOT/login`

## Run in production (PostgreSQL)
1. Create the role `fitness_app` and the database `fitness`.
2. `psql -U fitness_app -h localhost -d fitness -f db/schema.sql`
3. Set `DB_USER`, `DB_PASSWORD`, `FITNESS_SEED_PASSWORD` (12+ characters).
4. Start WildFly, deploy the PostgreSQL JDBC driver, and create the datasource
   `java:jboss/datasources/FitnessDS` using `${env.DB_USER}` and `${env.DB_PASSWORD}`.
5. `mvnw.cmd clean package -Pprod`, then deploy the WAR.

## Tests
`mvnw.cmd test` (17 tests)

- `WaitlistPromotionTest`: a cancellation promotes the first waitlisted member (H2).
- `ConcurrentCancelTest`: two simultaneous cancellations promote two different members.
- `ClassAdminServiceTest`: capacity and deletion rules, with Mockito.
- `ClassResourceTest`: status codes of the REST resource, with Mockito.

## Scopes
- `@Stateless`: business services, pooled, one transaction per call.
- `@SessionScoped`: `UserSession` keeps the logged-in user between requests.
- `@Singleton @Startup`: `DataSeeder` runs once at startup.
- `@RequestScoped`: REST resources, one instance per request.

## API
See `docs/api.md` and `docs/requests.http`.

## Test accounts (development only)
| Email | Password |
|---|---|
| admin@fitness.test | Admin123! |
| coach@fitness.test | Coach123! |
| member@fitness.test | Member123! |
| member2@fitness.test | Member123! |

In production these accounts use `FITNESS_SEED_PASSWORD`.

## Known limitations
- No self-registration or account management.
- Field-level error messages on the create forms only (not on rename, capacity or edit).
- The booking API does not return the booking id.