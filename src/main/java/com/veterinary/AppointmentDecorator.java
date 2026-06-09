package com.veterinary;

public abstract class AppointmentDecorator implements IAppointment {
    protected final IAppointment appointment;

    protected AppointmentDecorator(IAppointment appointment) {
        this.appointment = appointment;
    }

    @Override
    public Tutor getTutor() {
        return appointment.getTutor();
    }

    @Override
    public Animal getAnimal() {
        return appointment.getAnimal();
    }

    @Override
    public VeterinaryService getVeterinaryService() {
        return appointment.getVeterinaryService();
    }

    @Override
    public Double getBaseValue() {
        return appointment.getBaseValue();
    }

    @Override
    public Double getFinalValue() {
        return appointment.getFinalValue();
    }

    @Override
    public AppointmentState getCurrentSituation() {
        return appointment.getCurrentSituation();
    }

    @Override
    public void changeSituation(AppointmentState newState) {
        appointment.changeSituation(newState);
    }
}
