
package com.domain.strategy;


public class PharmacistStrategy implements AccessControlStrategy{
    @Override
    public boolean canAccess(String feature) {
        return feature.equals("ViewPrescriptions");
    }
}
