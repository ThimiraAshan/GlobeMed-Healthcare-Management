
package com.domain.visitor;

import com.domain.dto.TreatmentRow;
import java.util.List;


public class TreatmentHistoryElement implements MedicalDataElement{
    private final List<TreatmentRow> rows;

    public TreatmentHistoryElement(List<TreatmentRow> rows) {
        this.rows = rows;
    }

    @Override
    public void accept(MedicalDataVisitor v) {
        v.visit(this);
    }

    public List<TreatmentRow> getRows() {
        return rows;
    }
}
