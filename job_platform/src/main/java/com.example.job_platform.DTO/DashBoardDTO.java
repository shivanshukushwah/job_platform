package com.example.job_platform.DTO;



public class DashBoardDTO {
    public Long totalJobPosts;
    public Long totalApplications;
    public Long totalEmployees;
    public Long totalRecruiters;
    

    public DashBoardDTO() {}

    public DashBoardDTO(Long totalJobPosts, Long totalApplications, Long totalEmployees, Long totalRecruiters) {
        this.totalJobPosts = totalJobPosts;
        this.totalApplications = totalApplications;
        this.totalEmployees = totalEmployees;
        this.totalRecruiters = totalRecruiters;
    }
    public Long getTotalJobPosts() {
        return totalJobPosts;
    }   
    public void setTotalJobPosts(Long totalJobPosts) {
        this.totalJobPosts = totalJobPosts;
    }

    public Long getTotalApplications() {
        return totalApplications;
    }
    public void setTotalApplications(Long totalApplications) {
        this.totalApplications = totalApplications;
    }
    public Long getTotalEmployees() {
        return totalEmployees;
    }
    public void setTotalEmployees(Long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }
    public Long getTotalRecruiters() {
        return totalRecruiters;
    }
    public void setTotalRecruiters(Long totalRecruiters) {
        this.totalRecruiters = totalRecruiters;
    }
    
    
}
