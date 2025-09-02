package com.example.job_platform.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.job_platform.Service.AuthService;
import org.springframework.DTO.AuthResponse;
import org.springframework.DTO.RegisterRequest;
import org.springframework.DTO.loginRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }
    @GetMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody loginRequest request) {
        return ResponseEntity.ok(authService.login(request));
   }
}  
