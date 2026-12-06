package com.jobportal;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/jobs") class JobController {
 final JobRepo jobs; final UserRepo users;
 JobController(JobRepo j,UserRepo u){jobs=j;users=u;}
 @GetMapping List<Job> search(@RequestParam(required=false) String q){
  if(q==null||q.isBlank()) return jobs.findAll();
  String[] t=q.toLowerCase().trim().split("[,\\s]+");
  return jobs.findAll().stream().filter(j->{
   String all=((j.title==null?"":j.title)+" "+(j.company==null?"":j.company)+" "+(j.location==null?"":j.location)+" "+(j.description==null?"":j.description)).toLowerCase();
   for(String w:t) if(!w.isEmpty()&&!all.contains(w)) return false; return true; }).toList(); }
 @GetMapping("/mine") List<Job> mine(Authentication a){ return jobs.findByRecruiter(users.findByEmail(a.getName()).get()); }
 @GetMapping("/{id}") ResponseEntity<Job> one(@PathVariable Long id){ return jobs.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping Job add(@RequestBody Job j,Authentication a){ j.id=null; j.recruiter=users.findByEmail(a.getName()).get(); return jobs.save(j); }
 @PutMapping("/{id}") ResponseEntity<?> update(@PathVariable Long id,@RequestBody Job in,Authentication a){
  Job j=jobs.findById(id).orElse(null); if(j==null) return ResponseEntity.notFound().build();
  if(!j.recruiter.email.equals(a.getName())) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Not your job");
  j.title=in.title; j.company=in.company; j.location=in.location; j.description=in.description; return ResponseEntity.ok(jobs.save(j)); }
 @DeleteMapping("/{id}") ResponseEntity<?> delete(@PathVariable Long id,Authentication a){
  Job j=jobs.findById(id).orElse(null); if(j==null) return ResponseEntity.notFound().build();
  if(!j.recruiter.email.equals(a.getName())) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Not your job");
  jobs.delete(j); return ResponseEntity.noContent().build(); }
}
