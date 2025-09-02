package com.example.job_platform.Entity;
import javax.persistence.*;
import javax.persistence.Table;
import com.example.job_platform.Enum.Status;


@Entity
@Table(name = "applications")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_post_id", nullable = false)
    private Long jobPostId;

    @Column(name = "applicant_email", nullable = false)
    private String applicantEmail;

    @Column(name = "resume_url")
    private String resumeUrl;

    @Column(name = "cover_letter")
    private String coverLetter;
    @Column(name = "status", nullable = false)
    private String status ; // Default status is Pending

    public Application(){}
    public Application(Long jobPostId, String applicantEmail, String resumeUrl, String coverLetter) {
        this.jobPostId = jobPostId;
        this.applicantEmail = applicantEmail;
        this.resumeUrl = resumeUrl;
        this.coverLetter = coverLetter;
        this.status = Status.APPLIED.name(); // Set default status to APPLIED
    } 

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getJobPostId() {
        return jobPostId;
    }

    public void setJobPostId(Long jobPostId) {
        this.jobPostId = jobPostId;
    }

    public String getApplicantEmail() {
        return applicantEmail;
    }

    public void setApplicantEmail(String applicantEmail) {
        this.applicantEmail = applicantEmail;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
    
}
