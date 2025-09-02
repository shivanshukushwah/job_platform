package com.examlple.job_platform.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import com.examlple.job_platform.Service.AuditLogService;
import com.examlple.job_platform.DTO.AuditLogDTO;
import java.time.LocalDateTime;
import java.util.List;



@RestController
@RequestMapping("/api/audit-logs")
public class AuditLogController {


    @Autowired
    private AuditLogService auditLogService;

    @PostMapping
    public ResponseEntity<String>getlogAction(@RequestBody AuditLogDTO auditLogDTO) {
        AuditLogDTO.setTimestamp(LocalDateTime.now().toString());
        AuditLogDTO createdLog = auditLogService.logAction(auditLogDTO);
        return ResponseEntity.ok(createdLog);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditLogDTO> getLogById(@PathVariable Long id) {
        AuditLogDTO log = auditLogService.getLogById(id);
        if (log != null) {
            return ResponseEntity.ok(log);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/module/{module}")
    public ResponseEntity<AuditLogDTO>getLogsByModule(@PathVariable String module) {
        List<AuditLogDTO> logs = auditLogService.getLogsByModule(module);
        return ResponseEntity.ok(logs);
    }
    @GetMapping("/actor/{actor}")
    public ResponseEntity<AuditLogDTO>getLogsByActor(@PathVariable String actor) {
        List<AuditLogDTO> logs = auditLogService.getLogsByActor(actor);
        return ResponseEntity.ok(logs);
    }
    

    
    
    
}
