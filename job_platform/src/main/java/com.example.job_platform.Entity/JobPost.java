package com.example.job_platform.Entity;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;




@Entity
@Table(name = "job_posts")
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String CompanyName;
    private String description;
    private String location;
    private String JobType;
    private String salaryRange;
    private String requirements;
    private String benefits;
    private LocalDate postedDate;
    private LocalDate applicationDeadline;
    private String recruiterEmail;


    public JobPost() {
    }   
    public JobPost(Long id, String title, String companyName, String description, String location, String jobType, String salaryRange, String requirements, String benefits, LocalDate postedDate, LocalDate applicationDeadline, String recruiterEmail) {
        this.id = id;
        this.title = title;
        this.CompanyName = companyName;
        this.description = description;
        this.location = location;
        this.JobType = jobType;
        this.salaryRange = salaryRange;
        this.requirements = requirements;
        this.benefits = benefits;
        this.postedDate = postedDate;
        this.applicationDeadline = applicationDeadline;
        this.recruiterEmail = recruiterEmail;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompanyName() {
        return CompanyName;
    }

    public void setCompanyName(String companyName) {
        this.CompanyName = companyName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getJobType() {
        return JobType;
    }

    public void setJobType(String jobType) {
        this.JobType = jobType;
    }

    public String getSalaryRange() {
        return salaryRange;
    }

    public void setSalaryRange(String salaryRange) {
        this.salaryRange = salaryRange;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getBenefits() {
        return benefits;
    }

    public void setBenefits(String benefits) {
        this.benefits = benefits;
    }

    public LocalDate getPostedDate() {
        return postedDate;
    }

    public void setPostedDate(LocalDate postedDate) {
        this.postedDate = postedDate;
    }

    public LocalDate getApplicationDeadline() {
        return applicationDeadline;
    }

    public void setApplicationDeadline(LocalDate applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public String getRecruiterEmail() {
        return recruiterEmail;
    }

    public void setRecruiterId(String recruiterEmail) {
        this.recruiterEmail = recruiterEmail;
    }
}
