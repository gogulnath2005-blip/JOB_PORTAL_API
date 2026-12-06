package com.jobportal;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="users") class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String name; @Column(unique=true,nullable=false) public String email;
 @JsonProperty(access=JsonProperty.Access.WRITE_ONLY) public String password;
 public String role; // SEEKER or RECRUITER
}
@Entity @Table(name="jobs") class Job {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String title, company, location; @Column(length=4000) public String description;
 @ManyToOne public User recruiter;
}
@Entity @Table(name="applications") class JobApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne public Job job; @ManyToOne public User seeker;
 public String resumePath, status="APPLIED"; public LocalDateTime appliedAt=LocalDateTime.now();
}
