package com.example.jobplatform;
import org.springframework.boot.autoconfigure.SpringBootApplication;    
import org.springframework.boot.SpringApplication;

@SpringBootApplication
@EnableEurekaClient
public class AuthServiceApplication {
    public static void main(String[] args) {
    SpringApplication.run(AuthServiceApplication.class, args);

    }   

}   

