package com.example.job_platform.Entity;
import javax.persistence.*;


@Entity
@Table(name = "recruiters")
public class Recruiter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String recruiterName;
    private String companyName;
    private String recruiterEmail;
    private String rcruiterPhoneNumber;
    private String companyDescription;
    private String companyLogoUrl;
    private String companyWebsite;
    private String companyAddress;
    private String companyIndustry;

    public Recruiter() {
    }
    public Recruiter(Long id, String recruiterName, String companyName, String recruiterEmail, String rcruiterPhoneNumber, String companyDescription, String companyLogoUrl, String companyWebsite, String companyAddress, String companyIndustry) {
        this.id = id;
        this.recruiterName = recruiterName;
        this.companyName = companyName;
        this.recruiterEmail = recruiterEmail;
        this.rcruiterPhoneNumber = rcruiterPhoneNumber;
        this.companyDescription = companyDescription;
        this.companyLogoUrl = companyLogoUrl;
        this.companyWebsite = companyWebsite;
        this.companyAddress = companyAddress;
        this.companyIndustry = companyIndustry;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecruiterName() {
        return recruiterName;
    }

    public void setRecruiterName(String recruiterName) {
        this.recruiterName = recruiterName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getRecruiterEmail() {
        return recruiterEmail;
    }

    public void setRecruiterEmail(String recruiterEmail) {
        this.recruiterEmail = recruiterEmail;
    }

    public String getRcruiterPhoneNumber() {
        return rcruiterPhoneNumber;
    }

    public void setRcruiterPhoneNumber(String rcruiterPhoneNumber) {
        this.rcruiterPhoneNumber = rcruiterPhoneNumber;
    }

    public String getCompanyDescription() {
        return companyDescription;
    }

    public void setCompanyDescription(String companyDescription) {
        this.companyDescription = companyDescription;
    }

    public String getCompanyLogoUrl() {
        return companyLogoUrl;
    }

    public void setCompanyLogoUrl(String companyLogoUrl) {
        this.companyLogoUrl = companyLogoUrl;
    }

    public String getCompanyWebsite() {
        return companyWebsite;
    }

    public void setCompanyWebsite(String companyWebsite) {
        this.companyWebsite = companyWebsite;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    public String getCompanyIndustry() {
        return companyIndustry;
    }

    public void setCompanyIndustry(String companyIndustry) {
        this.companyIndustry = companyIndustry;
    }
}
