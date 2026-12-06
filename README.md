# Job Portal (Spring Boot + MySQL)
Run: create MySQL, edit `application.properties` credentials, then `mvn spring-boot:run` and open http://localhost:8080
(Tables auto-created by JPA; `db/schema.sql` is the equivalent manual script.)

## Architecture
```mermaid
flowchart LR
 B[Browser: HTML/CSS/Bootstrap/JS] -->|REST + HTTP Basic| S[Spring Security]
 S --> C[Controllers - Spring MVC] --> R[Spring Data JPA Repos] --> D[(MySQL)]
 C --> F[(uploads/ resumes)]
```
## Postman endpoints (Basic Auth = email/password)
| Method | URL | Role |
|---|---|---|
| POST | /api/auth/register `{name,email,password,role}` | public |
| GET | /api/auth/me | any |
| GET | /api/jobs?q=java | public |
| POST/PUT/DELETE | /api/jobs, /api/jobs/{id} | RECRUITER (owner) |
| POST | /api/applications/apply/{jobId} (form-data `resume`) | SEEKER |
| GET | /api/applications/my | SEEKER |
| GET | /api/applications/job/{jobId} | RECRUITER |
| PUT | /api/applications/{id}/status?value=SHORTLISTED | RECRUITER |

## Pages (src/main/resources/static)
index, jobs (search), job (details + apply), login, register, seeker-dashboard (status tracking),
recruiter-dashboard, post-job (add/edit), applicants (resume download + status update). Shared: common.js, style.css.


## Run with the included Maven launcher (Windows)

This project includes `mvnw.cmd`. You do not need to install Maven globally.
The first run downloads the official Apache Maven 3.9.9 distribution into
`%USERPROFILE%\\.m2\\wrapper\\dists`; later runs reuse that local copy.

From this project folder, run:

```powershell
.\\mvnw.cmd -version
.\\mvnw.cmd spring-boot:run
```

Java 17 or newer is required by this project's `pom.xml`. MySQL Server must
also be installed and running, and `src/main/resources/application.properties`
must contain the correct database username and password.
