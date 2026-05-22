
package com.domain.strategy;


public class ReceptionistStrategy implements AccessControlStrategy{
   @Override
    public boolean canAccess(String feature) {
        return feature.equals("Appointments") ||
               feature.equals("Payments");
    }
}
