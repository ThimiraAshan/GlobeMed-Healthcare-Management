package com.domain.command;

import com.domain.builder.Appointment;
import com.domain.service.AppointmentService;

public class ScheduleAppointmentCommand implements Command {
    private Appointment appointment;
    private AppointmentService service;

    public ScheduleAppointmentCommand(Appointment appointment, AppointmentService service) {
        this.appointment = appointment;
        this.service = service;
    }

    @Override
    public void execute() {
        service.scheduleAppointment(appointment);
    }
}
