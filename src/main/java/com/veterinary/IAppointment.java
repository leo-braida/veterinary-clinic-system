package com.veterinary;

public interface IAppointment {
    Tutor getTutor();
    Animal getAnimal();
    VeterinaryService getVeterinaryService();
    Double getBaseValue();
    Double getFinalValue();
    AppointmentState getCurrentSituation();
    void changeSituation(AppointmentState newState);
}
