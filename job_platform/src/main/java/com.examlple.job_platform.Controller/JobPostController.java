package com.example.job_platform.Controller;
import com.example.job_platform.Service.JobPostService;
import com.example.job_platform.DTO.JobPostDTO;
import com.example.job_platform.Entity.JobPost;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/api/jobposts")
public class JobPostController {
    

    @Autowired
    private JobPostService jobPostService;


    @PostMapping
    public ResponseEntity<JobPost> createJob(@RequestBody JobPostDTO jobPostDTO) {
        
        return ResponseEntity.ok(jobPostService.createJob(jobPostDTO));
   }

   @GetMapping
   public ResponseEntity<List<JobPost>> getAllJobs() {
       return ResponseEntity.ok(jobPostService.getAllJobs());
   }

   @GetMapping("/recruiters/{recruiterEmail}")
    public ResponseEntity<List<JobPost>> getJobsByRecruiterEmail(@PathVariable String recruiterEmail) {
         return ResponseEntity.ok(jobPostService.searchJobsByRecruiterEmail(recruiterEmail));
    }


    @GetMapping("/search/title/{title}")
    public ResponseEntity<List<JobPost>> searchJobsByTitle(@PathVariable String title) {
        return ResponseEntity.ok(jobPostService.searchJobsByTitle(title));
    }

    @GetMapping("/search/company/{companyName}")
    public ResponseEntity<List<JobPost>> searchJobsByCompany(@PathVariable String companyName) {
        return ResponseEntity.ok(jobPostService.searchJobsByCompany(companyName));
    }

    @GetMapping("/search/type/{jobType}")
    public ResponseEntity<List<JobPost>> searchJobsByType(@PathVariable String jobType) {
        return ResponseEntity.ok(jobPostService.searchJobsByType(jobType));
    }
    @GetMapping("/search/location/{location}")
    public ResponseEntity<List<JobPost>> searchJobsByLocation(@PathVariable String location) {  
        return ResponseEntity.ok(jobPostService.searchJobsByLocation(location));

    }

   
}    
