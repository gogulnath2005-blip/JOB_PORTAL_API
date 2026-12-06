package com.jobportal;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
@Configuration class CorsConfig implements WebMvcConfigurer {
 public void addCorsMappings(CorsRegistry r){
  r.addMapping("/api/**").allowedOrigins("http://127.0.0.1:5500","http://localhost:5500","http://127.0.0.1:5501","http://localhost:5501")
   .allowedMethods("GET","POST","PUT","DELETE","OPTIONS").allowedHeaders("*"); }
}
