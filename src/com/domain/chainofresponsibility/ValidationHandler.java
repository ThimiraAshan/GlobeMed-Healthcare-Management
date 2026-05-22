
package com.domain.chainofresponsibility;

import com.domain.dto.BillingRequest;
import javax.swing.JOptionPane;


public class ValidationHandler implements BillingHandler{
    private BillingHandler next;

    @Override
    public void handle(BillingRequest request) {
        if (request.getTotalAmount() <= 0 || request.getPaymentAmount() < request.getTotalAmount()) {
            JOptionPane.showMessageDialog(null, "Invalid payment amount", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (next != null) next.handle(request);
    }

    @Override
    public BillingHandler setNext(BillingHandler next) {
        this.next = next;
        return this;
    }
}
