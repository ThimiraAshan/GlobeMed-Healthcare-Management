
package com.domain.chainofresponsibility;

import com.domain.dbconnection.DB;
import com.domain.dto.BillingRequest;
import javax.swing.JOptionPane;


public class PaymentHandler implements BillingHandler {

    @Override
    public void handle(BillingRequest request) {
        try {
            double finalAmount = request.getTotalAmount() * (1 - request.getDiscountRate());
            String updateQuery = "UPDATE `billing` SET "
                    + "`Billing_amount` = " + finalAmount + ", "
                    + "`Billing_date` = NOW(), "
                    + "`billing_status_bs_id` = 2 "
                    + "WHERE `Billing_id` = '" + request.getBillingId() + "'";
            DB.Execute(updateQuery);

            if (request.hasInsurance()) {
                String insertClaim = "INSERT INTO `insuarance_claims` "
                        + "(`insurance_provider`, `processed_by`, `billing_Billing_id`, `insuarance_status_is_id`) "
                        + "VALUES ('" + request.getInsuranceProvider() + "', 'GlobMed', '" + request.getBillingId() + "', 1)";
                DB.Execute(insertClaim);
            }

            JOptionPane.showMessageDialog(null, "Payment successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Payment failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public BillingHandler setNext(BillingHandler next) {
        return this;
    }
}
