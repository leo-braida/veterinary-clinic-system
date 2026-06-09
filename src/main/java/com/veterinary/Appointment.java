package com.veterinary;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

@SuppressWarnings("deprecation")
public class Appointment extends Observable implements IAppointment {
    private final Tutor tutor;
    private final Animal animal;
    private final VeterinaryService service;
    private final Double baseValue;
    private AppointmentState situation;
    private final List<Observer> observers;

    public Appointment(Tutor tutor, Animal animal, VeterinaryService service, Double baseValue) {
        this.tutor = tutor;
        this.animal = animal;
        this.service = service;
        this.baseValue = baseValue;
        this.situation = ScheduledState.getInstance();
        this.observers = new ArrayList<>();
    }

    @Override
    public Tutor getTutor() {
        return tutor;
    }

    @Override
    public Animal getAnimal() {
        return animal;
    }

    @Override
    public VeterinaryService getVeterinaryService() {
        return service;
    }

    @Override
    public Double getBaseValue() {
        return baseValue;
    }

    @Override
    public Double getFinalValue() {
        return baseValue;
    }

    @Override
    public AppointmentState getCurrentSituation() {
        return situation;
    }

    @Override
    public void changeSituation(AppointmentState newState) {
        this.situation = newState;
        setChanged();
        notifyObservers(this);
    }

    public void attach(Observer observer) {
        addObserver(observer);
    }

    public void detach(Observer observer) {
        deleteObserver(observer);
    }

    @Override
    public void addObserver(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void deleteObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(Object arg) {
        if (hasChanged()) {
            for (Observer observer : new ArrayList<>(observers)) {
                if (situation instanceof InProgressState && observer instanceof Tutor) {
                    observer.update(this, arg);
                } else if (situation instanceof CanceledState && observer instanceof Veterinary) {
                    observer.update(this, arg);
                } else if (situation instanceof FinalizedState && observer instanceof Reception) {
                    observer.update(this, arg);
                }
            }
            clearChanged();
        }
    }

    public static class Builder {
        private final Tutor tutor;
        private final Animal animal;
        private final VeterinaryService service;
        private Double baseValue;

        public Builder(Tutor tutor, Animal animal, VeterinaryService service) {
            if (tutor == null || animal == null || service == null) {
                throw new IllegalArgumentException("Tutor, animal, and service are required.");
            }
            this.tutor = tutor;
            this.animal = animal;
            this.service = service;
            this.baseValue = service.getBasePrice();
        }

        public Builder baseValue(Double baseValue) {
            this.baseValue = baseValue;
            return this;
        }

        public Appointment build() {
            return new Appointment(tutor, animal, service, baseValue);
        }
    }
}
