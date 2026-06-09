package com.veterinary;

import java.util.Observable;
import java.util.Observer;

@SuppressWarnings("deprecation")
public class Reception implements Observer {
    private String lastNotification;

    @Override
    public void update(Observable o, Object arg) {
        this.lastNotification = "Appointment finished.";
    }

    public String getLastNotification() {
        return lastNotification;
    }

    public void clearLastNotification() {
        this.lastNotification = null;
    }
}
