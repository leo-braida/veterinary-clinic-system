package com.veterinary;

import java.util.Observable;
import java.util.Observer;

@SuppressWarnings("deprecation")
public class Tutor extends Person implements Observer {
    private String lastNotification;

    public Tutor(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }

    public String contactInformation() {
        return name + " - Email: " + email + ", Phone: " + phoneNumber;
    }

    @Override
    public void update(Observable o, Object arg) {
        this.lastNotification = "Tutor, your appointment has begun.";
    }

    public String getLastNotification() {
        return lastNotification;
    }

    public void clearLastNotification() {
        this.lastNotification = null;
    }
}
