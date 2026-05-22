
package com.domain.adapter;

import com.domain.dbconnection.DB;

public class VitalsAdapter {

    public void saveVitals(int patientId, int userId, String bp, String hr, String weight, String height) throws Exception {
        String query = "INSERT INTO patient_vitals (user_id, patients_patient_id, blood_pressure, heart_rate, weight, recorded_at, height) "
                + "VALUES ('" + userId + "', '" + patientId + "', '" + bp + "', '" + hr + "', '" + weight + "', NOW(), '" + height + "')";
        DB.Execute(query);
    }
}
