package com.veterinary;

public class BathServiceAddon extends AppointmentDecorator {
    private final double addonCost;

    public BathServiceAddon(IAppointment appointment) {
        this(appointment, 20.0);
    }

    public BathServiceAddon(IAppointment appointment, double addonCost) {
        super(appointment);
        this.addonCost = addonCost;
    }

    @Override
    public Double getFinalValue() {
        return appointment.getFinalValue() + addonCost;
    }
}
