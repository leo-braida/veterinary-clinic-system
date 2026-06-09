package com.veterinary;

public class HomeCareTax extends AppointmentDecorator {
    private final double taxAmount;

    public HomeCareTax(IAppointment appointment) {
        this(appointment, 15.0);
    }

    public HomeCareTax(IAppointment appointment, double taxAmount) {
        super(appointment);
        this.taxAmount = taxAmount;
    }

    @Override
    public Double getFinalValue() {
        return appointment.getFinalValue() + taxAmount;
    }
}
