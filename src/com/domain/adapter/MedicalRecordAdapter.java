
package com.domain.adapter;

import com.domain.dbconnection.DB;

public class MedicalRecordAdapter {
    public void saveRecord(int patientId, int userId, String diagnosis, String treatment, String prescription) throws Exception {
        String query = "INSERT INTO medical_records (diagnosis, treatment_plan, created_at, patients_patient_id, user_id, prescriptions) " +
                       "VALUES ('" + diagnosis + "', '" + treatment + "', NOW(), '" + patientId + "', '" + userId + "', '" + prescription + "')";
        DB.Execute(query);
    }
}

