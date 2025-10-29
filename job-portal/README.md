# Job Portal (Spring Boot)

A sample Spring Boot 3.x Job Portal REST API with JWT authentication (candidate & recruiter roles), using H2 by default.
Includes Dockerfile and optional docker-compose for MySQL.

## Features
- Candidate & Recruiter registration and login (JWT)
- Role-based endpoints (recruiter-only job posting & viewing own jobs)
- Apply to jobs, view applicants
- H2 in-memory database by default
- Dockerfile to containerize the app
- Sample credentials and basic Postman collection file

## Run locally
Requirements: Java 17+, Maven

```bash
mvn clean package
java -jar target/job-portal-0.0.1-SNAPSHOT.jar
```

H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:jobdb)

## Docker
Build and run the image:
```bash
docker build -t job-portal:latest .
docker run -p 8080:8080 job-portal:latest
```

## Sample credentials (pre-created via SQL file or register via API)
- Recruiter: recruiter@example.com / password (ROLE_RECRUITER)
- Candidate: candidate@example.com / password (ROLE_CANDIDATE)

## APIs (high level)
- POST /api/auth/register/candidate
- POST /api/auth/register/recruiter
- POST /api/auth/login
- GET /api/candidates/profile (secured)
- PUT /api/candidates/profile (secured)
- GET /api/jobs/search?skill=&location=
- POST /api/jobs/{id}/apply (candidate)
- POST /api/jobs (recruiter)
- GET /api/jobs/mine (recruiter)
- GET /api/applications/{jobId} (recruiter)
- GET /api/jobs
- GET /api/jobs/{id}

See controllers for exact request/response shapes.
