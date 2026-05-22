
package com.domain.visitor;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;

import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class JasperReportVisitor implements MedicalDataVisitor {

    private final Map<String, Object> params = new HashMap<>();
    private JRTableModelDataSource dataSource;

    @Override
    public void visit(PatientRecordElement p) {
        params.put("Parameter1", p.getName());
        params.put("Parameter2", p.getContact());
        params.put("Parameter3", p.getGender());
        params.put("Parameter4", p.getAge());
        params.put("Parameter5", p.getDob());
        params.put("Parameter6", p.getBp());
        params.put("Parameter7", p.getHr());
        params.put("Parameter8", p.getWt());
        params.put("Parameter9", p.getHt());
    }

    @Override
    public void visit(TreatmentHistoryElement h) {
        List<com.domain.dto.TreatmentRow> rows = h.getRows();
        Object[][] data = new Object[rows.size()][4];
        for (int i = 0; i < rows.size(); i++) {
            com.domain.dto.TreatmentRow tr = rows.get(i);
            data[i][0] = tr.diagnosis();
            data[i][1] = tr.treatment();
            data[i][2] = tr.prescriptions();
            data[i][3] = tr.createdAt();
        }
        dataSource = new JRTableModelDataSource(
                new DefaultTableModel(data, new String[]{"Diagnosis", "Treatment Plan", "Prescriptions", "Created At"})
        );
    }

    @Override
    public JasperPrint generateReport() {
        try {
            return JasperFillManager.fillReport(
                    "src/com/domain/reports/medicalReport.jasper",
                    params,
                    dataSource
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
