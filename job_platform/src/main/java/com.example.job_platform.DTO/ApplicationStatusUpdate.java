package com.example.job_platform.DTO;
import com.example.job_platform.Enum.Status;




public class ApplicationStatusUpdate {

public Long applicationId;
public Status status;



public ApplicationStatusUpdate() {}
public ApplicationStatusUpdate(Long applicationId, Status status) {
    this.applicationId = applicationId;
    this.status = status;
    
}
