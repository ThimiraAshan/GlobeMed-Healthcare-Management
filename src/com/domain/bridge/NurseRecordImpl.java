
package com.domain.bridge;

import com.domain.adapter.VitalsAdapter;


public class NurseRecordImpl implements RecordImplementor{
    @Override
    public void save(int patientId, int userId, String bp, String hrWeightHeight) throws Exception {
        String[] parts = hrWeightHeight.split(",");
        new VitalsAdapter().saveVitals(patientId, userId, bp, parts[0], parts[1], parts[2]);
    }
}
