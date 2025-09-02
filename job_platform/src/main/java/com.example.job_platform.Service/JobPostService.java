package com.example.job_platform.Service;
import com.example.job_platform.Repository.JobPostRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.job_platform.DTO.JobPost;
import com.example.job_platform.Entity.JobPost;

@Service
public class JobPostService {


    @Autowired
    private JobPostRepository jobPostRepository;


    public JobPost createJob(JobPostDTO jobPostDTO) {
        JobPost jobPost = new JobPost();
        jobPost.setId(jobPostDTO.getId());
        jobPost.setTitle(jobPostDTO.getTitle());
        jobPost.setCompanyName(jobPostDTO.getCompanyName());
        jobPost.setJobType(jobPostDTO.getJobType());
        jobPost.setLocation(jobPostDTO.getLocation());
        jobPost.setDescription(jobPostDTO.getDescription());
        jobPost.setSalary(jobPostDTO.getSalary());
        jobPost.setPostedDate(jobPostDTO.getPostedDate());
        jobPost.setExpiryDate(jobPostDTO.getExpiryDate());
        jobPost.setRecruiterEmail(jobPostDTO.getRecruiterEmail());
        // Set other fields as necessary
        return jobPostRepository.save(jobPost);
    }
    

    public List<JobPost> getAllJobs() {
        return jobPostRepository.findAll();
    }

    public list<JobPost> searchJobsByTitle(String title) {
        return jobPostRepository.findByTitleContaining(title);
    }

    public List<JobPost> searchJobsByCompany(String companyName) {
        return jobPostRepository.findByCompanyName(companyName);
    }

    public List<JobPost> searchJobsByType(JobType jobType) {
        return jobPostRepository.findByJobType(jobType);
    }

    public List<JobPost> searchJobsByLocation(String location) {
        return jobPostRepository.findByLocation(location);
    }
    public List<JobPost> searchJobsByRecruiterEmail(String recruiterEmail) {
        return jobPostRepository.findByRecruiterEmail(recruiterEmail);
    }
     

}
