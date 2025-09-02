package com.example.job_platform.DTO;




public class PaidSubscriptionDTO {
    

    public Long id;
    public Long recruiterId;
    public Long employeesId; // Assuming this is the ID of the recruiter who purchased the subscription

    public Long planId;
    public String userEmail; // Assuming this is the email of the user who purchased the subscription
    public String planName;
    public int maxJob;
    public int maxProfile;
    public int validityDays;
    public double prices;
    public String startDate;
    public String endDate;
    public double amount;
    public String currency;
    public String invoiceUrl;
    public String payementStatus; // Assuming this is a string representation of the enum

    public PaidSubscriptionDTO() {
    }

    public PaidSubscriptionDTO(Long id, Long recruiterId,Long employeesId, Long planId, String userEmail, String currency,  String planName, int maxJob, int maxProfile, int validityDays, double prices, String startDate, String endDate, double amount, String invoiceUrl, String payementStatus) {
        this.id = id;
        this.recruiterId = recruiterId;
        this.planId = planId;
        this.employeesId = employeesId;
        this.userEmail = userEmail;
        this.planName = planName;
        this.maxJob = maxJob;
        this.maxProfile = maxProfile;
        this.validityDays = validityDays;
        this.prices = prices;
        this.startDate = startDate;
        this.endDate = endDate;
        this.amount = amount;
        this.currency = currency;
        this.invoiceUrl = invoiceUrl;
        this.payementStatus = payementStatus;
    }
}
