
package com.domain.visitor;
import net.sf.jasperreports.engine.JasperPrint;

public interface MedicalDataVisitor {
     void visit(PatientRecordElement patient);
    void visit(TreatmentHistoryElement history);
    JasperPrint generateReport();
}
