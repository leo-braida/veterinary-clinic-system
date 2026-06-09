package com.veterinary;

public class InProgressState implements AppointmentState {
    private static InProgressState instance;

    private InProgressState() {}

    public static synchronized InProgressState getInstance() {
        if (instance == null) {
            instance = new InProgressState();
        }
        return instance;
    }

    @Override
    public void finalizeAppointment(Appointment appointment) {
        appointment.changeSituation(FinalizedState.getInstance());
    }

    @Override
    public String toString() {
        return "In Progress";
    }
}
