package com.example.job_platform.DTO;




public class ApplicationRequestDTO {

    public Long jobPostId;
    public String employeeEmail;

   
    public ApplicationRequestDTO(){}
    public ApplicationRequestDTO(Long jobPostId, String employeeEmail) {
        this.jobPostId = jobPostId;
        this.employeeEmail = employeeEmail;
    }

    
}
