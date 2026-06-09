package com.veterinary;

public class FinalizedState implements AppointmentState {
    private static FinalizedState instance;

    private FinalizedState() {}

    public static synchronized FinalizedState getInstance() {
        if (instance == null) {
            instance = new FinalizedState();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "Finalized";
    }
}
