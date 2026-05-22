
package com.domain.decorator;


public interface PatientRecordService {
    void saveRecord(int patientId, int userId, String d1, String d2) throws Exception;
}
