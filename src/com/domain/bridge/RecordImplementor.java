
package com.domain.bridge;

public interface RecordImplementor {
    void save(int patientId, int userId, String data1, String data2) throws Exception;
}
