# CRUDSpringBootDemo

A Spring Boot application scaffold with Spring MVC, Thymeleaf, Spring Data JPA,
validation, and PostgreSQL.

## Run

Use Java 21 or newer. Create a PostgreSQL database named `crud-demo`, then set
the connection credentials before running the application. In PowerShell:

```powershell
$env:DB_USERNAME = 'postgres'
$env:DB_PASSWORD = 'your-postgres-password'
.\gradlew.bat bootRun
```

By default, the application connects to `jdbc:postgresql://localhost:5432/crud-demo`
as `postgres`. Override the defaults with `DB_URL`, `DB_USERNAME`, and
`DB_PASSWORD` (for example, in the IntelliJ run configuration's environment
variables). The application updates the schema as entities are added; users are
stored in the `public.users` table.

All endpoints require HTTP Basic authentication. The default development
username is `user`; Spring Boot generates a password and prints it in the
application startup log. Replace the development credentials before deploying
the application.
