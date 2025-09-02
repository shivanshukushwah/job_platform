package com.example.job_platform.DTO;





public class AuditLogDTO {

    public Long id;
    public String action;
    public String actor;
    public String target;
    public String timestamp;
    public String module;



    public AuditLogDTO() {
    }
    public AuditLogDTO(Long id, String action, String actor, String target, String timestamp, String module) {
        this.id = id;
        this.action = action;
        this.actor = actor;
        this.target = target;
        this.timestamp = timestamp;
        this.module = module;
    }
    
}
