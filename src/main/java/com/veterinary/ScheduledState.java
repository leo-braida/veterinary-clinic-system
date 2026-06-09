package com.veterinary;

public class ScheduledState implements AppointmentState {
    private static ScheduledState instance;

    private ScheduledState() {}

    public static synchronized ScheduledState getInstance() {
        if (instance == null) {
            instance = new ScheduledState();
        }
        return instance;
    }

    @Override
    public void startCare(Appointment appointment) {
        appointment.changeSituation(InProgressState.getInstance());
    }

    @Override
    public void cancelAppointment(Appointment appointment) {
        appointment.changeSituation(CanceledState.getInstance());
    }

    @Override
    public String toString() {
        return "Scheduled";
    }
}
