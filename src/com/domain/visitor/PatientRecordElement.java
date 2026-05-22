
package com.domain.visitor;

/**
 *
 * @author Shehan Kaushalya
 */
public class PatientRecordElement implements MedicalDataElement{
    private final String patientId, name, contact, gender, dob, bp, hr, wt, ht;

    public PatientRecordElement(String patientId, String name, String contact, String gender,
                                String dob, String bp, String hr, String wt, String ht) {
        this.patientId = patientId;
        this.name = name;
        this.contact = contact;
        this.gender = gender;
        this.dob = dob;
        this.bp = bp;
        this.hr = hr;
        this.wt = wt;
        this.ht = ht;
    }

    @Override
    public void accept(MedicalDataVisitor v) {
        v.visit(this);
    }

    public String getName() { return name; }
    public String getContact() { return contact; }
    public String getGender() { return gender; }
    public String getDob() { return dob; }
    public String getBp() { return bp; }
    public String getHr() { return hr; }
    public String getWt() { return wt; }
    public String getHt() { return ht; }

    public String getAge() {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            java.util.Date birthDate = sdf.parse(this.dob);
            java.util.Calendar today = java.util.Calendar.getInstance();
            java.util.Calendar birth = java.util.Calendar.getInstance();
            birth.setTime(birthDate);
            int age = today.get(java.util.Calendar.YEAR) - birth.get(java.util.Calendar.YEAR);
            if (today.get(java.util.Calendar.DAY_OF_YEAR) < birth.get(java.util.Calendar.DAY_OF_YEAR)) {
                age--;
            }
            return String.valueOf(age);
        } catch (Exception e) {
            return "0";
        }
    }
    
}
