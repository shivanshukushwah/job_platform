package com.example.job_platform.Repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;





@Repository
public class JobPostRepository extends JpaRepository<JobPost, Long> {
    // Custom query methods can be defined here if needed
    // For example, you can find job posts by title, company, etc.
    List<JobPost> findByTitleContaining(String title);
    List<JobPost> findByCompanyName(String companyName);
    List<JobPost> findByJobType(JobType jobType);
    List <JobPost> findByLocation(String location);
    List<JobPost> findByRecruiterEmail(String recruiterEmail);
}
