
package com.domain.strategy;


public class DoctorStrategy implements AccessControlStrategy {

    @Override
    public boolean canAccess(String feature) {
        return feature.equals("PatientVitalsData");
    }
}
