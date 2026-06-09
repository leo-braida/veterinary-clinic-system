package com.veterinary;

public interface AppointmentState {
    default void startCare(Appointment appointment) {
        throw new IllegalStateException("Cannot start care from state: " + this);
    }

    default void finalizeAppointment(Appointment appointment) {
        throw new IllegalStateException("Cannot finalize appointment from state: " + this);
    }

    default void cancelAppointment(Appointment appointment) {
        throw new IllegalStateException("Cannot cancel appointment from state: " + this);
    }
}
