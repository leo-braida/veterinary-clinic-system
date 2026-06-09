package com.veterinary;

import java.util.Observable;
import java.util.Observer;

@SuppressWarnings("deprecation")
public class Veterinary extends Person implements Observer {
    private String lastNotification;

    public Veterinary(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof Appointment) {
            Appointment app = (Appointment) o;
            this.lastNotification = app.getAnimal().getName() + "'s appointment was cancelled.";
        }
    }

    public String getLastNotification() {
        return lastNotification;
    }

    public void clearLastNotification() {
        this.lastNotification = null;
    }
}
