package com.example.job_platform.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.job_platform.Entity.PaidSubscription;
import java.util.List;




public interface PaidSuscriptionRepository extends JpaRepository<PaidSubscription, Long> {
    
    // Method to find subscriptions by user email
    List<PaidSubscription> findByUserEmail(String userEmail);
    
    // Method to find subscriptions by recruiter ID
    List<PaidSubscription> findByRecruiterId(Long recruiterId);
    
    // Method to find subscriptions by employee ID
    List<PaidSubscription> findByEmployeesId(Long employeesId);
    
    // Method to find subscriptions by plan ID
    List<PaidSubscription> findByPlanId(Long planId);
    
}
