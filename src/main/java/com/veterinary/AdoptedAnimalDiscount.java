package com.veterinary;

public class AdoptedAnimalDiscount extends AppointmentDecorator {
    private final double discountPercentage;

    public AdoptedAnimalDiscount(IAppointment appointment) {
        this(appointment, 0.10);
    }

    public AdoptedAnimalDiscount(IAppointment appointment, double discountPercentage) {
        super(appointment);
        this.discountPercentage = discountPercentage;
    }

    @Override
    public Double getFinalValue() {
        return appointment.getFinalValue() * (1.0 - discountPercentage);
    }
}
