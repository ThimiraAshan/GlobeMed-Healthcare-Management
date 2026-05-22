
package com.domain.service;


public class RBACService {

    public static boolean canScheduleAppointment(String role) {
        return role.equalsIgnoreCase("Receptionist");
    }
}
