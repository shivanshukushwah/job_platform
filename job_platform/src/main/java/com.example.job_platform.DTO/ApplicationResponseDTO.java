package com.example.job_platform.DTO;
import com.example.job_platform.Enum.Status;






public class ApplicationResponseDTO {

    public Long id;
    public Long jobPostId;
    public String employeeEmail;
    public Status status;
    
    

    public ApplicationResponseDTO() {}
    public ApplicationResponseDTO(Long id, Long jobPostId, String employeeEmail, Status status) {
        this.id = id;
        this.jobPostId = jobPostId;
        this.employeeEmail = employeeEmail;
        this.status = status;
    }
}
