package com.example.job_platform.Service;
import com.example.job_platform.Repository.PaidSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.job_platform.Enum.PayementStatus;
import com.example.job_platform.Enum.Role;
import com.example.job_platform.DTO.ApplicationStatusUpdate;
import com.example.job_platform.Entity.PaidSubscription;
import java.util.List;
import com.example.job_platform.DTO.PaidSubscriptionDTO;
import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import com.example.job_platform.Security.InvoiceGenerator;







@Service 
public class PaidSubscriptionService {

    @Autowired
    private PaidSubscriptionRepository paidSubscriptionRepository;

    
    public PaidSubscriptionDTO createSubscription(PaidSubscriptionDTO sub) {
        PaidSubscription sub = new PaidSubscription();
        sub.setId(dto.id);
        sub.setemployeeId(dto.empoyeeId);
        sub.setRecruiterId(dto.recruiterId);
        sub.setUserEmail(dto.userEmail);
        sub.setPaymentStatus(dto.paymentStatus);
        sub.setStartDate(dto.startDate);
        sub.setEndDate(dto.endDate);
        sub.setInvoiceUrl(dto.invoiceUrl);
        sub.setSubscriptionType(dto.subscriptionType);
        PaidSubscription savedSubscription = paidSubscriptionRepository.save(sub);

        return mapToDTO(savedSubscription);

    }

    public List<PaidSubscriptionDTO> getSubscriptionsByUserEmail(String userEmail) {
        List<PaidSubscription> subscriptions = paidSubscriptionRepository.findByUserEmail(userEmail);
        return subscriptions.stream().map(this::mapToDTO).toList();
    }

    public List<PaidSubscriptionDTO> getSubscriptionsByRecruiterId(Long recruiterId ) {
        List<PaidSubscription> subscriptions = paidSubscriptionRepository.findByRecruiterId(recruiterId);
        return subscriptions.stream().map(this::mapToDTO).toList();
    }
    public List<PaidSubscriptionDTO> getSubscriptionsByEmployeeId(Long employeeId) {
        List<PaidSubscription> subscriptions = paidSubscriptionRepository.findByEmployeeId(employeeId);
        return subscriptions.stream().map(this::mapToDTO).toList();
    }


    public List<PaidSubscriptionDTO> getAll(){
        return paidSubscriptionRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    public ByteArrayInputStream generateInvoice(Long id) {
        PaidSubscription subscription = paidSubscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found with id: " + id));

        // Logic to generate invoice as a ByteArrayInputStream
        // This is a placeholder; actual implementation will depend on how you generate invoices
       \

        return invoiceGenerator.generateInvoice(subscription); // Assuming you have an invoiceGenerator service
    }



    private PaidSubscriptionDTO mapToDTO(PaidSubscription subscription) {
        PaidSubscriptionDTO dto = new PaidSubscriptionDTO();
        dto.setId(subscription.getId());
        dto.setEmployeeId(subscription.getEmployeeId());
        dto.setRecruiterId(subscription.getRecruiterId());
        dto.setUserEmail(subscription.getUserEmail());
        dto.setPaymentStatus(subscription.getPaymentStatus());
        dto.setStartDate(subscription.getStartDate());
        dto.setEndDate(subscription.getEndDate());
        dto.setInvoiceUrl(subscription.getInvoiceUrl());
        dto.setSubscriptionType(subscription.getSubscriptionType());
        return dto;
    }
    
}
