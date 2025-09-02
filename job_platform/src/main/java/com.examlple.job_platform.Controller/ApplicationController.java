package com.example.job_platform.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.job_platform.Service.ApplicationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.job_platform.DTO.ApplicationRequestDTO;
import com.example.job_platform.DTO.ApplicationResponseDTO;
import com.example.job_platform.DTO.ApplicationStatusUpdate;


@RestController
@RequestMapping("/api/application")

public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;



    @PostMapping("/apply")
    public ResponseEntity<sting>applyJob(@RequestBody ApplicationRequestDTO applicationRequest) {
        applicationService.applyJob(applicationRequest);
        return ResponseEntity.ok("Application submitted successfully");
    }

    @GetMapping("/job/{employeeEmail}")
    public ResponseEntity<List<ApplicationResponseDTO>> getApplicationsByEmployeeEmail(@PathVariable String employeeEmail) {
        List<ApplicationResponseDTO> applications = applicationService.getByEmployeeEmail(employeeEmail);
        return ResponseEntity.ok(applications);
    }


    @GetMapping("/jobpost/{jobPostId}")
    public ResponseEntity<List<ApplicationResponseDTO>> getApplicationsByJobPostId(@PathVariable Long jobPostId) {
        List<ApplicationResponseDTO> applications = applicationService.getByJobPostId(jobPostId);
        return ResponseEntity.ok(applications);
    }


    @PostMapping("/updateStatus")
    public ResponseEntity<String> updateApplicationStatus(@RequestBody ApplicationStatusUpdate statusUpdate) {
        applicationService.updateApplicationStatus(statusUpdate.getApplicationId(), statusUpdate.getStatus());
        return ResponseEntity.ok("Application status updated successfully");
        
    }
    


}
