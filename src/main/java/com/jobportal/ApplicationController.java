package com.jobportal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.util.*;
@RestController @RequestMapping("/api/applications") class ApplicationController {
 final AppRepo apps; final JobRepo jobs; final UserRepo users;
 @Value("${app.upload-dir}") String dir;
 ApplicationController(AppRepo a,JobRepo j,UserRepo u){apps=a;jobs=j;users=u;}
 @PostMapping(value="/apply/{jobId}",consumes="multipart/form-data")
 ResponseEntity<?> apply(@PathVariable Long jobId,@RequestParam("resume") MultipartFile f,Authentication a) throws Exception {
  Job j=jobs.findById(jobId).orElse(null); if(j==null) return ResponseEntity.notFound().build();
  User s=users.findByEmail(a.getName()).get();
  if(apps.existsByJobAndSeeker(j,s)) return ResponseEntity.status(HttpStatus.CONFLICT).body("Already applied");
  String n=f.getOriginalFilename()==null?"":f.getOriginalFilename().toLowerCase();
  if(!(n.endsWith(".pdf")||n.endsWith(".doc")||n.endsWith(".docx"))) return ResponseEntity.badRequest().body("Resume must be PDF/DOC/DOCX");
  Files.createDirectories(Paths.get(dir));
  String stored=UUID.randomUUID()+"_"+Paths.get(n).getFileName();
  Files.copy(f.getInputStream(),Paths.get(dir,stored));
  JobApplication x=new JobApplication(); x.job=j; x.seeker=s; x.resumePath=stored; return ResponseEntity.ok(apps.save(x)); }
 @GetMapping("/my") List<JobApplication> my(Authentication a){ return apps.findBySeeker(users.findByEmail(a.getName()).get()); }
 @GetMapping("/job/{jobId}") ResponseEntity<?> forJob(@PathVariable Long jobId,Authentication a){
  Job j=jobs.findById(jobId).orElse(null); if(j==null) return ResponseEntity.notFound().build();
  if(!j.recruiter.email.equals(a.getName())) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
  return ResponseEntity.ok(apps.findByJob(j)); }
 @PutMapping("/{id}/status") ResponseEntity<?> status(@PathVariable Long id,@RequestParam String value,Authentication a){
  JobApplication x=apps.findById(id).orElse(null); if(x==null) return ResponseEntity.notFound().build();
  if(!x.job.recruiter.email.equals(a.getName())) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
  if(!List.of("APPLIED","SHORTLISTED","REJECTED","HIRED").contains(value)) return ResponseEntity.badRequest().body("Invalid status");
  x.status=value; return ResponseEntity.ok(apps.save(x)); }
 @GetMapping("/{id}/resume") ResponseEntity<?> resume(@PathVariable Long id,Authentication a) throws Exception {
  JobApplication x=apps.findById(id).orElse(null); if(x==null) return ResponseEntity.notFound().build();
  if(!x.job.recruiter.email.equals(a.getName())) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
  return ResponseEntity.ok().header("Content-Disposition","attachment; filename=\""+x.resumePath+"\"").body(Files.readAllBytes(Paths.get(dir,x.resumePath))); }
}
