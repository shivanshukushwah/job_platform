package com.example.job_platform.DTO;
public class EmployeeDTO {
    public Long id;
    public String firstname;
    public String lastname;
    public String email;
    public String phoneNumber;
    public String qualification;
    public String CollegeName;
    public String imageUrl;
    public String resumeUrl;


    public EmployeeDTO() {
    }
    public EmployeeDTO(Long id, String firstname, String lastname, String email, String phoneNumber, String qualification, String CollegeName, String imageUrl, String resumeUrl) {
        this.id = id;
        this.firstname = name;
        this.lastname = lastname;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.qualification = qualification;
        this.CollegeName = CollegeName;
        this.imageUrl = imageUrl;
        this.resumeUrl = resumeUrl;
    }
}
