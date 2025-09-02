package com.example.job_platform.DTO;





public class SystemStatusDTO {

    public int totalUsers;
    public int totalRecruiters;
    public int toatalEmployees;
    public int totalJobPosts;
    public int totalApplications;



    public SystemStatusDTO() {
    }
    public SystemStatusDTO(int totalUsers, int totalRecruiters, int toatalEmployees, int totalJobPosts, int totalApplications) {
        this.totalUsers = totalUsers;
        this.totalRecruiters = totalRecruiters;
        this.toatalEmployees = toatalEmployees;
        this.totalJobPosts = totalJobPosts;
        this.totalApplications = totalApplications;
    }

    

    
}
