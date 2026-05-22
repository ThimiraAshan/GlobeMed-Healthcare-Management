
package com.domain.service;

import com.domain.builder.Appointment;
import com.domain.dbconnection.DB;
import java.text.SimpleDateFormat;


public class AppointmentService {
    public void scheduleAppointment(Appointment appointment) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dateStr = sdf.format(appointment.getDate());

            String query = "INSERT INTO appointments " +
                           "(appointment_date, Patients_patient_id, User_id, Clinic_Clinic_id, appointment_status_as_id) " +
                           "VALUES ('" + dateStr + "', '" + appointment.getPatientId() + "', '" 
                           + appointment.getDoctorId() + "', '" + appointment.getClinicId() + "', '1')";
            DB.Execute(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
