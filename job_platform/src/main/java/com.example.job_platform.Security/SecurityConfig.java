package com.example.job_platform.Security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> 
                .requestMatchers("/api/auth/**","/api/employee" , "/api/recruiter").permitAll() // Allow public access to authentication endpoints
                .anyRequest().authenticated() // All other requests require authentication
                .httpBasic() // Enable HTTP Basic authentication
            )
               
        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Use BCrypt for password encoding
        
        }
        @Bean
        public AuthentcationManger authManager (AuthenticationConfiguration config) throws Exception {
            return config.getAuthenticationManager(); // Provide the authentication manager bean
        }
}