
package com.domain.decorator;


public abstract class RecordDecorator implements PatientRecordService {

    protected PatientRecordService service;

    public RecordDecorator(PatientRecordService service) {
        this.service = service;
    }
}
