
package com.domain.bridge;

import com.domain.adapter.MedicalRecordAdapter;

public class DoctorRecordImpl implements RecordImplementor {
    @Override
    public void save(int patientId, int userId, String diagnosis, String treatmentPrescription) throws Exception {
        String[] parts = treatmentPrescription.split(",", 2);
        String treatment = parts[0];
        String prescription = parts.length > 1 ? parts[1] : "";
        new MedicalRecordAdapter().saveRecord(patientId, userId, diagnosis, treatment, prescription);
    }
}

