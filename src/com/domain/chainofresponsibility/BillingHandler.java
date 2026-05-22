
package com.domain.chainofresponsibility;

import com.domain.dto.BillingRequest;


public interface BillingHandler {

    void handle(BillingRequest request);

    BillingHandler setNext(BillingHandler next);
}
