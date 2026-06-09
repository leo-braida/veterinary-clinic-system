package com.veterinary;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DecoratorTest {

    private final Tutor testTutor = new Tutor("Jane Doe", "jane@example.com", "555-1234");
    private final Animal testAnimal = new Animal("Max", "Dog", "Labrador");
    private final VeterinaryService testService = new VeterinaryService("Standard Consultation", 100.0);

    @Test
    public void testFinalValueWithoutDecorators() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        assertEquals(100.0, appointment.getFinalValue());
    }

    @Test
    public void testFinalValueWithSingleHomeCareTax() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        IAppointment decorated = new HomeCareTax(appointment, 15.0);
        assertEquals(115.0, decorated.getFinalValue());
    }

    @Test
    public void testFinalValueWithSingleAdoptedAnimalDiscount() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        IAppointment decorated = new AdoptedAnimalDiscount(appointment, 0.10);
        assertEquals(90.0, decorated.getFinalValue());
    }

    @Test
    public void testFinalValueWithMultipleDecoratorsChained() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);

        IAppointment decorated = new BathServiceAddon(
            new AdoptedAnimalDiscount(
                new HomeCareTax(appointment, 15.0),
                0.10
            ),
            20.0
        );

        assertEquals(123.5, decorated.getFinalValue(), 0.001);
    }

    @Test
    public void testFinalValueWithDifferentDecoratorChainingOrder() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);

        IAppointment decorated = new AdoptedAnimalDiscount(
            new BathServiceAddon(
                new HomeCareTax(appointment, 15.0),
                20.0
            ),
            0.10
        );

        assertEquals(121.5, decorated.getFinalValue(), 0.001);
    }
}
