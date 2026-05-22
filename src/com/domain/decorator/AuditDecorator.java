
package com.domain.decorator;

import com.domain.dbconnection.DB;

public class AuditDecorator extends RecordDecorator{
    private final String action;

    public AuditDecorator(PatientRecordService service, String action) {
        super(service);
        this.action = action;
    }

    @Override
    public void saveRecord(int patientId, int userId, String d1, String d2) throws Exception {
        service.saveRecord(patientId, userId, d1, d2);
        DB.Execute("INSERT INTO audit_log (action, timestamp, user_id) " +
                   "VALUES ('" + action + "', NOW(), '" + userId + "')");
    }
}
