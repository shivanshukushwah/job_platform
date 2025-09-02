package com.example.job_platform.Repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.job_platform.Entity.Recruiter;
import java.util.Optional;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    // Custom query methods can be defined here if needed
    Optional<Recruiter> findByRecruiterEmail(String email);
    Optional<Recruiter> findByCompanyName(String companyName);


    
}
