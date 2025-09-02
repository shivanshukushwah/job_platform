package com.example.job_platform.Entity;
import jakarta.persistence.*;





@Entity
@Table(name = "paid_subscriptions")

public class PaidSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private Long recruiterId;
    private Long employeesId;
    private Long planId;
    private Double amount;


    private LocalDate startDate;
    private LocalDate endDate;
    private String currency;
    private String userEmail;

    private PayementStatus payementStatus;
    
    private String invoiceUrl;



    public PaidSubscription() {
    }
    public PaidSubscription(Long id, Long recruiterId, Long employeesId, Long planId,String userEmail, LocalDate startDate, LocalDate endDate, String invoiceUrl) {
        this.id = id;
        this.recruiterId = recruiterId;
        this.employeesId = employeesId;
        this.planId = planId;
        this.userEmail = userEmail;
        this.startDate = startDate;
        this.endDate = endDate;
        this.payementStatus = PayementStatus.PENDING; // Default status
        this.invoiceUrl = invoiceUrl;
        this.amount = amount;
        this.currency = currency;   
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getRecruiterId() {
        return recruiterId;
    }
    public void setRecruiterId(Long recruiterId) {
        this.recruiterId = recruiterId;
    }
    public Long getEmployeesId() {
        return employeesId;
    }
    public void setEmployeesId(Long employeesId) {
        this.employeesId = employeesId;
    }
    public Long getPlanId() {
        return planId;
    }
    public void setPlanId(Long planId) {
        this.planId = planId;
    }
    public String getUserEmail() {
        return userEmail;
    }
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public String getInvoiceUrl() {
        return invoiceUrl;
    }
    public void setInvoiceUrl(String invoiceUrl) {
        this.invoiceUrl = invoiceUrl;
    }
    public PayementStatus getPayementStatus() {
        return payementStatus;
    }
    public void setPayementStatus(PayementStatus payementStatus) {
        this.payementStatus = payementStatus;
    }
    public Double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    


    
}
