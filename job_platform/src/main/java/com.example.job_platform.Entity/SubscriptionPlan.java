package com.example.job_platform.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;


@Entity
@Table(name = "plans")
public class SubscriptionPlan {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
    private String planName;


    private int maxJob;
    private int maxProfile;
    private int validityDays;
    private double prices;


    public SubscriptionPlan() {
    }
    public SubscriptionPlan(Long id, String planName, int maxJob, int maxProfile, int validityDays, double prices) {
        this.id = id;
        this.planName = planName;
        this.maxJob = maxJob;
        this.maxProfile = maxProfile;
        this.validityDays = validityDays;
        this.prices = prices;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getPlanName() {
        return planName;
    }
    public void setPlanName(String planName) {
        this.planName = planName;
    }
    public int getMaxJob() {
        return maxJob;
    }
    public void setMaxJob(int maxJob) {
        this.maxJob = maxJob;
    }
    public int getMaxProfile() {
        return maxProfile;
    }
    public void setMaxProfile(int maxProfile) {
        this.maxProfile = maxProfile;
    }
    public int getValidityDays() {
        return validityDays;
    }
    public void setValidityDays(int validityDays) {
        this.validityDays = validityDays;
    }
    public double getPrices() {
        return prices;
    }
    public void setPrices(double prices) {
        this.prices = prices;
    }
      
    
}
