package com.example.job_platform.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;






public class SubscriptionPlanDTO {


    public long id;
    public String planName;

    public int maxJob;
    public int maxProfile;
    public int validityDays;
    public double prices;


    public SubscriptionPlanDTO() {
    }
    public SubscriptionPlanDTO(long id, String planName, int maxJob, int maxProfile, int validityDays, double prices) {
        this.id = id;
        this.planName = planName;
        this.maxJob = maxJob;
        this.maxProfile = maxProfile;
        this.validityDays = validityDays;
        this.prices = prices;
    }

    
}
