
package com.domain.dto;


public class BillingRequest {

    private String billingId;
    private double totalAmount;
    private String insuranceProvider;
    private double discountRate;
    private double paymentAmount;

    public BillingRequest(String billingId, double totalAmount, String insuranceProvider, double paymentAmount) {
        this.billingId = billingId;
        this.totalAmount = totalAmount;
        this.insuranceProvider = insuranceProvider;
        this.paymentAmount = paymentAmount;
    }

    public String getBillingId() {
        return billingId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getInsuranceProvider() {
        return insuranceProvider;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public boolean hasInsurance() {
        return insuranceProvider != null && !insuranceProvider.isEmpty();
    }
}
