/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.domain.strategy;

import com.domain.dto.BillingRequest;


public interface PaymentStrategy {
    void pay(BillingRequest request);
}
