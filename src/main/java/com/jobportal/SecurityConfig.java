package com.jobportal;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration class SecurityConfig {
 @Bean PasswordEncoder enc(){ return new BCryptPasswordEncoder(); }
 @Bean UserDetailsService uds(UserRepo r){ return e -> r.findByEmail(e)
   .map(u -> (UserDetails) org.springframework.security.core.userdetails.User.withUsername(u.email).password(u.password).roles(u.role).build())
   .orElseThrow(() -> new UsernameNotFoundException(e)); }
 @Bean SecurityFilterChain chain(HttpSecurity h) throws Exception {
  h.cors(Customizer.withDefaults()).csrf(AbstractHttpConfigurer::disable).httpBasic(b -> b.authenticationEntryPoint((q,r,e) -> r.sendError(401)))
   .authorizeHttpRequests(a -> a
    .requestMatchers("/","/*.html","/*.js","/*.css","/api/auth/register").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/jobs","/api/jobs/**").permitAll()
    .requestMatchers("/api/jobs/**").hasRole("RECRUITER")
    .requestMatchers("/api/applications/my","/api/applications/apply/**").hasRole("SEEKER")
    .requestMatchers("/api/applications/**").hasRole("RECRUITER")
    .anyRequest().authenticated());
  return h.build(); }
}
