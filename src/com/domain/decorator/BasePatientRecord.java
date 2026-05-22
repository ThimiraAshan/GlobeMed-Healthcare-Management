
package com.domain.decorator;

import com.domain.bridge.PatientRecord;


public class BasePatientRecord implements PatientRecordService {

    private PatientRecord record;

    public BasePatientRecord(PatientRecord record) {
        this.record = record;
    }

    @Override
    public void saveRecord(int patientId, int userId, String d1, String d2) throws Exception {
        record.save(patientId, userId, d1, d2);
    }
}
