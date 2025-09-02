package com.example.jobplatform;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@EntityScan(basePackages = {"com.example.jobplatform.Entity"})

public class JobPlatformApplication {


    public static void main(String[] args) {
        SpringApplication.run(JobPlatformApplication.class, args);
    }   
    
}
