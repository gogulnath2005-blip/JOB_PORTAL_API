package com.jobportal;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") class AuthController {
 final UserRepo users; final PasswordEncoder enc;
 AuthController(UserRepo u,PasswordEncoder e){users=u;enc=e;}
 @PostMapping("/register") ResponseEntity<?> register(@RequestBody User u){
  if(u.email==null||u.password==null||!("SEEKER".equals(u.role)||"RECRUITER".equals(u.role)))
   return ResponseEntity.badRequest().body("email, password and role (SEEKER/RECRUITER) required");
  if(users.findByEmail(u.email).isPresent()) return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already registered");
  u.id=null; u.password=enc.encode(u.password); return ResponseEntity.ok(users.save(u)); }
 @GetMapping("/me") User me(Authentication a){ return users.findByEmail(a.getName()).orElseThrow(); }
}
