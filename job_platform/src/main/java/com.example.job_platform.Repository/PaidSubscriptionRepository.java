package com.example.job_platform.Repository;
import com.example.job_platform.Enum.PayementStatus;
import com.example.job_platform.Enum.Role;
import com.example.job_platform.Enum.Status;
import com.example.job_platform.DTO.ApplicationStatusUpdate;
import java.util.List;




public interface PaidSubscriptionRepository expend JpaRepository<PaidSubscription, Long> {

    List<PaidSubscription> findByStatus(PayementStatus status);

    List<PaidSubscription> findByRole(Role role);

    List<PaidSubscription> findByApplicationStatus(ApplicationStatusUpdate applicationStatusUpdate);

    List<PaidSubscription> findByStatusAndRole(PayementStatus status, Role role);
    
}
