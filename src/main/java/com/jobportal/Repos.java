package com.jobportal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
interface UserRepo extends JpaRepository<User,Long>{ Optional<User> findByEmail(String e); }
interface JobRepo extends JpaRepository<Job,Long>{
 List<Job> findByTitleContainingIgnoreCaseOrLocationContainingIgnoreCaseOrCompanyContainingIgnoreCase(String t,String l,String c);
 List<Job> findByRecruiter(User r); }
interface AppRepo extends JpaRepository<JobApplication,Long>{
 List<JobApplication> findBySeeker(User s); List<JobApplication> findByJob(Job j); boolean existsByJobAndSeeker(Job j,User s); }
