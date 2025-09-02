package com.example.job_platform.Service;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.job_platform.Repository.AuditLogRepository;



@Service



public class AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public String logAction(AuditLogDTO auditLogDTO) {
        AuditLog auditLog = new AuditLog();
        auditLog.setAction(auditLogDTO.action);
        auditLog.setActor(auditLogDTO.actor);
        auditLog.setTarget(auditLogDTO.target);
        auditLog.setTimestamp(LocalDateTime.parse(auditLogDTO.timestamp));
        auditLog.setModule(auditLogDTO.module);
        auditLogRepository.save(auditLog);
        return "Action logged successfully";
    }


    public List<AuditLog> getLogByModule(String module) {
        return auditLogRepository.findByModule(module).stream().map(this::mapToDTO).collect(Collectors.toList());   
    }

    public List<AuditLog> getLogByActor(String actor) {
        return auditLogRepository.findByActor(actor).stream().map(this::mapToDTO).collect(Collectors.toList());   
    }

    private AuditLogDTO mapToDTO(AuditLog auditLog) {
        AuditLogDTO dto = new AuditLogDTO();
        dto.id = auditLog.getId();
        dto.action = auditLog.getAction();
        dto.actor = auditLog.getActor();
        dto.target = auditLog.getTarget();
        dto.timestamp = auditLog.getTimestamp().toString();
        dto.module = auditLog.getModule();
        return dto;
    }

} 
