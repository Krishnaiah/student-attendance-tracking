# Student Attendance Tracking and Management System

Spring Boot + Maven + PostgreSQL backend.

## Requirements
- Java 17+
- Maven 3.9+ (or use the Maven wrapper if added by your IDE)
- PostgreSQL

## Create the database
Create a PostgreSQL database named:
`student_attendance`

Default local settings in `application.properties`:
- username: postgres
- password: postgres
- port: 5432

Change them through environment variables:
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Run
Import as an existing Maven project in Eclipse/STS, then run:
`StudentAttendanceApplication.java`

Or:
`mvn spring-boot:run`

## Main endpoints
Students:
- POST   /api/students
- GET    /api/students
- GET    /api/students/{id}
- PUT    /api/students/{id}
- DELETE /api/students/{id}

Other entities expose the same CRUD pattern:
- /api/departments
- /api/teachers
- /api/subjects
- /api/classes
- /api/attendance-statuses
- /api/enrollments
- /api/allocations
- /api/sessions
- /api/attendance

## Notes
This is a starter backend. For production, add DTOs, exception handling,
pagination, authentication/authorization, audit fields, and business validation.
