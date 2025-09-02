package com.example.job_platform.DTO;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Email;
import java.time.LocalDate;





public class JobPostDTO {
    
    public Long id;
    public String jobTitle;
    public String jobDescription;   
    public String jobLocation;
    public String jobType; // Assuming jobType is a String, you can change it to
    public String salaryRange;
    public String requirements;
    public String benefits;
    public String postedDate; // Assuming date is in String format, you can change it to
    public String applicationDeadline; // Assuming date is in String format, you can change it to LocalDate
    public String recruiterEmail;
    public Local Date postedDate;

    public JobPostDTO() {
    }

    public JobPostDTO(Long id, String jobTitle, String jobDescription, String jobLocation, String jobType, String salaryRange, String requirements, String benefits, String postedDate, String applicationDeadline, String recruiterEmail) {
        this.id = id;
        this.jobTitle = jobTitle;
        this.jobDescription = jobDescription;
        this.jobLocation = jobLocation;
        this.jobType = jobType;
        this.salaryRange = salaryRange;
        this.requirements = requirements;
        this.benefits = benefits;
        this.postedDate = postedDate;
        this.applicationDeadline = applicationDeadline;
        this.recruiterEmail = recruiterEmail;
    }

}
