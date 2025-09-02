package com.example.job_platform.Controller;
import com.example.job_platform.DTO.PaidSubscriptionDTO;
import com.example.job_platform.Service.PaidSubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;





@RestController
@RequestMapping("/api/subscriptions")
public class PaidSubscriptionController {

    @Autowired
    private PaidSubscriptionService paidSubscriptionService;

    // Endpoint to create a new subscription
    @PostMapping
    public ResponseEntity<PaidSubscriptionDTO> createSubscription(@RequestBody PaidSubscriptionDTO subscriptionDTO) {
        PaidSubscriptionDTO createdSubscription = paidSubscriptionService.createSubscription(subscriptionDTO);
        return ResponseEntity.ok(createdSubscription);
    }

    // Endpoint to get subscriptions by user email
    @GetMapping("/user/{userEmail}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getSubscriptionsByUserEmail(@PathVariable String userEmail) {
        List<PaidSubscriptionDTO> subscriptions = paidSubscriptionService.getSubscriptionsByUserEmail(userEmail);
        return ResponseEntity.ok(subscriptions);
    }
    // Endpoint to get subscriptions by recruiter ID
    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getSubscriptionsByRecruiterId(@PathVariable Long recruiterId) {
        List<PaidSubscriptionDTO> subscriptions = paidSubscriptionService.getSubscriptionsByRecruiterId(recruiterId);
        return ResponseEntity.ok(subscriptions);
    }
    // Endpoint to get subscriptions by employee ID
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getSubscriptionsByEmployeeId(@PathVariable Long employeeId) {
        List<PaidSubscriptionDTO> subscriptions = paidSubscriptionService.getSubscriptionsByEmployeeId(employeeId);
        return ResponseEntity.ok(subscriptions);
    }
    // Endpoint to get all subscriptions
    @PostMapping("/all")
    public ResponseEntity<List<PaidSubscriptionDTO>> getAllSubscriptions() {
        List<PaidSubscriptionDTO> allSubscriptions = paidSubscriptionService.getAll();
        return ResponseEntity.ok(allSubscriptions);
    }
    @GetMapping("/invoice/{id}")
    public ResponseEntity<ByteArrayInputStream> generateInvoice(@PathVariable Long id) {    
        ByteArrayInputStream invoiceStream = paidSubscriptionService.generateInvoice(id);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=invoice.pdf");
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(invoiceStream));
    }

}
