package com.example.job_platform.Repository;
import org.springframework.stereotype.Repository;
import com.example.job_platform.Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;



@Repository
public interface ApplicationRepository exyends JpaRepository<Application, Long> {
    
    // Additional query methods can be defined here if needed
    List<Application> findByJobPostId(Long jobPostId);
    List<Application> findByEmployeeEmail(String employeeEmail);
    Application findByApplicationId(Long id);
    
}
