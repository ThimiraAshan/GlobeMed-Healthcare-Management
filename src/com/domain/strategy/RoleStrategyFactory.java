
package com.domain.strategy;

import com.domain.gui.basics.Session;

public class RoleStrategyFactory {

    public static AccessControlStrategy getStrategy(String role) {
        return switch (role.toLowerCase()) {
            case "admin" ->
                new AdminStrategy();
            case "receptionist" ->
                new ReceptionistStrategy();
            case "doctor" ->
                new DoctorStrategy();
            case "nurse" ->
                new NurseStrategy();
            case "pharmacist" ->
                new PharmacistStrategy();
            default ->
                feature -> false;
        };
    }
}
