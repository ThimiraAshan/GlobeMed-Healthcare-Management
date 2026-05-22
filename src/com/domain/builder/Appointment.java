package com.domain.builder;

import java.util.Date;

public class Appointment {
    private String patientId;
    private String doctorId;
    private String clinicId;
    private Date date;

    private Appointment(AppointmentBuilder builder) {
        this.patientId = builder.patientId;
        this.doctorId = builder.doctorId;
        this.clinicId = builder.clinicId;
        this.date = builder.date;
    }

    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getClinicId() { return clinicId; }
    public Date getDate() { return date; }

    public static class AppointmentBuilder {
        private String patientId;
        private String doctorId;
        private String clinicId;
        private Date date;

        public AppointmentBuilder setPatient(String patientId) {
            this.patientId = patientId; return this;
        }
        public AppointmentBuilder setDoctor(String doctorId) {
            this.doctorId = doctorId; return this;
        }
        public AppointmentBuilder setClinic(String clinicId) {
            this.clinicId = clinicId; return this;
        }
        public AppointmentBuilder setDate(Date date) {
            this.date = date; return this;
        }
        public Appointment build() {
            return new Appointment(this);
        }
    }
}
