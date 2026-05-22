
package com.domain.chainofresponsibility;

import com.domain.dto.BillingRequest;
import javax.swing.JOptionPane;


public class InsuranceHandler implements BillingHandler {

    private BillingHandler next;

    @Override
    public void handle(BillingRequest request) {
        if (request.hasInsurance()) {
            double discount = 0.0;
            switch (request.getInsuranceProvider()) {
                case "AIA Insurance" ->
                    discount = 0.30;
                case "Alliance Insurance" ->
                    discount = 0.25;
                case "Janashakthi Insurance" ->
                    discount = 0.20;
            }
            request.setDiscountRate(discount);
            JOptionPane.showMessageDialog(null, "Insurance discount applied: " + (discount * 100) + "%", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
        if (next != null) {
            next.handle(request);
        }
    }

    @Override
    public BillingHandler setNext(BillingHandler next) {
        this.next = next;
        return this;
    }
}
