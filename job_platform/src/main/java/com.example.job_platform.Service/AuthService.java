package com.example.job_platform.Service;
import com.example.job_platform.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.job_platform.Security.JWTUtil;
import com.example.job_platform.Entity.User;
import com.example.job_platform.DTO.RegisterRequest;
import com.example.job_platform.DTO.AuthResponse;
import com.example.job_platform.DTO.loginRequest;
@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtil jwtUtil;

    public void register (RegisterRequest request ){
        User user = new User();
        user.setId(request.id);
        user.setName(request.name);
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password)); // Encode the password
        user.setRole(request.role);


        userRepository.save(user); // Save the user to the database
    }

    public AuthResponse longin(loginRequest request) {
        User user = userRepository.findByEmail(request.email);
        if (user != null && passwordEncoder.matches(request.password, user.getPassword())) 
            String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getRole());
    }   
    throw new RuntimeException("Invalid email or password");
    }

