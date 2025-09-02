package com.example.job_platform.DTO;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;





public class RecruiterDTO {
    
    public Long id;
    public String recruiterName;
    public String companyName;
    public String recruiterEmail;
    public String recruiterPhoneNumber;
    public String companyDescription;
    public String companyLogoUrl;
    public String companyWebsite;
    public String companyAddress;
    public String companyIndustry;





    public RecruiterDTO() {
    }
    public RecruiterDTO(Long id, String recruiterName, String companyName, String recruiterEmail, String recruiterPhoneNumber, String companyDescription, String companyLogoUrl, String companyWebsite, String companyAddress, String companyIndustry) {
        this.id = id;
        this.recruiterName = recruiterName;
        this.companyName = companyName;
        this.recruiterEmail = recruiterEmail;
        this.recruiterPhoneNumber = recruiterPhoneNumber;
        this.companyDescription = companyDescription;
        this.companyLogoUrl = companyLogoUrl;
        this.companyWebsite = companyWebsite;
        this.companyAddress = companyAddress;
        this.companyIndustry = companyIndustry;
    }



}
