package com.veterinary;

public class CanceledState implements AppointmentState {
    private static CanceledState instance;

    private CanceledState() {}

    public static synchronized CanceledState getInstance() {
        if (instance == null) {
            instance = new CanceledState();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "Canceled";
    }
}
