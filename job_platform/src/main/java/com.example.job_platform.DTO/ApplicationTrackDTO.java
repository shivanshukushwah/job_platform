package com.example.job_platform.DTO;



public class ApplicationTrackDTO {

    public LocalDate applicationDate;
    public long applications;

   public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    public long getApplications() {
        return applications;
    }

    public void setApplications(long applications) {
        this.applications = applications;
    }

    

}
