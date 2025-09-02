package com.example.job_platform.Repository;
import com.example.job_platform.Entity.AuditLog;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByActor(String actor);

    List<AuditLog> findByModule(String module);
    
}