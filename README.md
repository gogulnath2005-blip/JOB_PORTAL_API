# 💼 Job Portal – Java Full Stack Web Application

### Connecting Job Seekers with Career Opportunities 🚀

A full-stack Job Portal application developed using **Java, Spring Boot, Spring Data JPA, MySQL, HTML, CSS, and JavaScript**.

The application provides a platform where recruiters can publish and manage job opportunities, while job seekers can explore available jobs, apply for positions, upload resumes, and track their application status.

---

## 🌟 Project Overview

The Job Portal is designed to simplify the recruitment process by bringing recruiters and job seekers together on a single platform.

Recruiters can create job postings, manage their listings, view applicants, download resumes, and update application statuses.

Job seekers can search for jobs, view job descriptions, submit applications with resumes, and monitor their application progress through a dedicated dashboard.

The application uses a Spring Boot backend, REST APIs, and MySQL database for persistent data management.

---

## ✨ Key Features

### 👨‍💼 Job Seeker Module

- User registration and login.
- Browse available job opportunities.
- Search jobs using keywords.
- View detailed job descriptions.
- Apply for jobs with resume upload.
- View submitted applications.
- Track application status.
- Access a personalized seeker dashboard.

### 🏢 Recruiter Module

- Recruiter registration and login.
- Post new job opportunities.
- Edit existing job postings.
- Delete job postings.
- Manage recruiter-owned jobs.
- View applicants for posted jobs.
- Download applicant resumes.
- Update application statuses.

### 📋 Application Management

- Online job application submission.
- Resume upload using multipart form-data.
- Application tracking.
- Recruiter-side applicant management.
- Application status updates.

### 🔐 Authentication and Authorization

- Basic Authentication using email and password.
- Role-based access for SEEKER and RECRUITER.
- Public job listing and registration endpoints.
- Recruiter ownership checks for job management.
- Role-specific application operations.

---

## 🛠️ Technologies Used

| Technology      | Purpose                         |
| --------------- | ------------------------------- |
| Java 17+        | Backend programming             |
| Spring Boot     | Application framework           |
| Spring Web      | REST API development            |
| Spring Data JPA | Database operations             |
| Hibernate       | Object-relational mapping       |
| MySQL           | Relational database             |
| HTML5           | Frontend structure              |
| CSS3            | Responsive user interface       |
| JavaScript      | Frontend functionality          |
| Maven Wrapper   | Dependency and build management |
| Postman         | API testing                     |
| Git & GitHub    | Version control                 |

---

## 🏗️ Application Architecture

The application follows a frontend-backend-database architecture.

```text
              JOB PORTAL APPLICATION
                       |
          +------------+------------+
          |                         |
       FRONTEND                  BACKEND
          |                         |
     HTML / CSS / JS            Spring Boot
          |                         |
          |                    REST Controllers
          |                         |
          |                    Service Logic
          |                         |
          |                    Spring Data JPA
          |                         |
          |                         |
          +-------------------------+
                                    |
                                  MySQL
                                    |
                              Persistent Data
```

### Application Workflow

1. Users register as either SEEKER or RECRUITER.
2. Users log in using their email and password.
3. Recruiters create and publish job opportunities.
4. Job seekers search and explore available jobs.
5. Job seekers apply for jobs and upload their resumes.
6. Recruiters view applicants and download resumes.
7. Recruiters update application statuses.
8. Job seekers track their application progress.

---

## 📂 Project Structure

```text
Job-Portal/
│
├── .mvn/
│   └── wrapper/
│
├── db/
│   └── schema.sql
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/jobportal/
│       │       ├── controller/
│       │       ├── service/
│       │       ├── repository/
│       │       ├── entity/
│       │       └── ...
│       │
│       └── resources/
│           ├── static/
│           │   ├── index.html
│           │   ├── jobs.html
│           │   ├── job.html
│           │   ├── login.html
│           │   ├── register.html
│           │   ├── seeker-dashboard.html
│           │   ├── recruiter-dashboard.html
│           │   ├── post-job.html
│           │   ├── applicants.html
│           │   ├── common.js
│           │   └── style.css
│           │
│           └── application.properties
│
├── .gitignore
├── mvnw.cmd
├── pom.xml
└── README.md
```

*Note: The package and subfolder names above illustrate the logical project organization; adjust them to match your actual source tree.*

---

## 🔌 REST API Endpoints

The backend exposes REST APIs for authentication, job management, and job applications.

### 1. Authentication APIs

| Method | Endpoint             | Description              | Access        |
| ------ | -------------------- | ------------------------ | ------------- |
| POST   | `/api/auth/register` | Register a user          | Public        |
| GET    | `/api/auth/me`       | Get current user details | Authenticated |

**Registration request example:**

```json
{
  "name": "John",
  "email": "john@example.com",
  "password": "password123",
  "role": "SEEKER"
}
```

### 2. Job Management APIs

| Method | Endpoint           | Description  | Access            |
| ------ | ------------------ | ------------ | ----------------- |
| GET    | `/api/jobs?q=java` | Search jobs  | Public            |
| POST   | `/api/jobs`        | Create a job | RECRUITER         |
| PUT    | `/api/jobs/{id}`   | Update a job | RECRUITER (Owner) |
| DELETE | `/api/jobs/{id}`   | Delete a job | RECRUITER (Owner) |

### 3. Job Application APIs

| Method | Endpoint                                          | Description                 | Access    |
| ------ | ------------------------------------------------- | --------------------------- | --------- |
| POST   | `/api/applications/apply/{jobId}`                 | Apply for a job with resume | SEEKER    |
| GET    | `/api/applications/my`                            | View my applications        | SEEKER    |
| GET    | `/api/applications/job/{jobId}`                   | View applicants for a job   | RECRUITER |
| PUT    | `/api/applications/{id}/status?value=SHORTLISTED` | Update application status   | RECRUITER |

### Authentication

The APIs use **Basic Authentication** with the user's email and password.

For application submission, use `multipart/form-data` with the field name:

```text
resume
```

---

## ⚙️ Installation and Setup

### Prerequisites

Install the following software:

- Java JDK 17 or newer.
- MySQL Server.
- Visual Studio Code or IntelliJ IDEA.
- Git.
- Postman (optional, for API testing).

**Important:** Maven does not need to be installed globally. This project includes Maven Wrapper.

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/JOB_PORTAL_API.git
```

Navigate to the project folder:

```bash
cd JOB_PORTAL_API
```

### Step 2: Create MySQL Database

Start your MySQL server and execute:

```sql
CREATE DATABASE jobportal;
```

### Step 3: Configure Database Connection

Open:

```text
src/main/resources/application.properties
```

Update the MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL password.

The project uses JPA to automatically create or update database tables. Alternatively, `db/schema.sql` is provided as a manual database schema script.

### Step 4: Run the Application

**Windows PowerShell:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

Check Maven Wrapper:

```powershell
.\mvnw.cmd -version
```

### Step 5: Access the Application

Open your browser:

[**http://localhost:8080**](http://localhost:8080)

The application serves its frontend pages through Spring Boot.

---

## 🧪 API Testing with Postman

You can test the backend REST APIs using Postman.

1. Start the Spring Boot application.
2. Open Postman.
3. Enter the required API endpoint.
4. Select the appropriate HTTP method.
5. Configure Basic Authentication using email and password where required.
6. Send JSON requests for registration and job management.
7. Use form-data for resume uploads.
8. Verify the API responses.

---

## 📊 Main Application Modules

| Module                 | Responsibilities                       |
| ---------------------- | -------------------------------------- |
| Authentication         | Registration and user authentication   |
| Job Management         | Create, update, delete and search jobs |
| Application Management | Submit and manage applications         |
| Resume Management      | Upload and download resumes            |
| Seeker Dashboard       | Track submitted applications           |
| Recruiter Dashboard    | Manage jobs and applicants             |

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing RESTful APIs using Spring Boot.
- Building backend applications using Java.
- Implementing database connectivity using MySQL.
- Performing CRUD operations using Spring Data JPA.
- Implementing Basic Authentication.
- Working with role-based authorization.
- Handling multipart file uploads.
- Integrating frontend JavaScript with backend REST APIs.
- Testing APIs using Postman.
- Managing dependencies using Maven Wrapper.
- Maintaining projects using Git and GitHub.

---

## 🚀 Future Enhancements

- Email notifications for application updates.
- Advanced job filtering and search.
- Recruiter and seeker profile management.
- Forgot password and password reset functionality.
- Pagination and sorting for job listings.
- Cloud deployment and centralized file storage.
- Improved authentication and security.

---

## 👨‍💻 Developer

**Developed by:** Gokul

**Project Name:** Job Portal Application

**Domain:** Java Full Stack Development

**Backend:** Java | Spring Boot | Spring Data JPA

**Database:** MySQL

**Frontend:** HTML | CSS | JavaScript

**GitHub:** [https://github.com/gogulnath2005-blip/JOB_PORTAL_API](https://github.com/gogulnath2005-blip/JOB_PORTAL_API)

---

## ⭐ Support

If you find this project useful, consider giving the repository a ⭐ on GitHub.

**Thank you for visiting my project!**

