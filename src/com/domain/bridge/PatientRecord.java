package com.domain.bridge;


public abstract class PatientRecord {
    protected RecordImplementor impl;

    public PatientRecord(RecordImplementor impl) {
        this.impl = impl;
    }

    public abstract void save(int patientId, int userId, String d1, String d2) throws Exception;
}
