package com.veterinary;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SuppressWarnings("deprecation")
public class ObserverTest {

    private final Animal testAnimal = new Animal("Max", "Dog", "Labrador");
    private final VeterinaryService testService = new VeterinaryService("Standard Consultation", 100.0);

    @Test
    public void testTutorNotifierCalledOnStartCare() {
        Tutor testTutor = new Tutor("Jane Doe", "jane@example.com", "555-1234");
        Tutor tutorSpy = spy(testTutor);
        Veterinary vetSpy = spy(new Veterinary("Dr. Smith", "smith@example.com", "555-9876"));
        Reception receptionSpy = spy(new Reception());

        Appointment appointment = new Appointment(tutorSpy, testAnimal, testService, 100.0);

        appointment.attach(tutorSpy);
        appointment.attach(vetSpy);
        appointment.attach(receptionSpy);

        appointment.getCurrentSituation().startCare(appointment);

        verify(tutorSpy, times(1)).update(appointment, appointment);
        verifyNoInteractions(vetSpy, receptionSpy);

        assertEquals("Tutor, your appointment has begun.", tutorSpy.getLastNotification());
        assertNull(vetSpy.getLastNotification());
        assertNull(receptionSpy.getLastNotification());
    }

    @Test
    public void testVetNotifierCalledOnCancel() {
        Tutor testTutor = new Tutor("Jane Doe", "jane@example.com", "555-1234");
        Tutor tutorSpy = spy(testTutor);
        Veterinary vetSpy = spy(new Veterinary("Dr. Smith", "smith@example.com", "555-9876"));
        Reception receptionSpy = spy(new Reception());

        Appointment appointment = new Appointment(tutorSpy, testAnimal, testService, 100.0);

        appointment.attach(tutorSpy);
        appointment.attach(vetSpy);
        appointment.attach(receptionSpy);

        appointment.getCurrentSituation().cancelAppointment(appointment);

        verify(vetSpy, times(1)).update(appointment, appointment);
        verifyNoInteractions(tutorSpy, receptionSpy);

        assertEquals("Max's appointment was cancelled.", vetSpy.getLastNotification());
        assertNull(tutorSpy.getLastNotification());
        assertNull(receptionSpy.getLastNotification());
    }

    @Test
    public void testReceptionNotifierCalledOnFinalize() {
        Tutor testTutor = new Tutor("Jane Doe", "jane@example.com", "555-1234");
        Tutor tutorSpy = spy(testTutor);
        Veterinary vetSpy = spy(new Veterinary("Dr. Smith", "smith@example.com", "555-9876"));
        Reception receptionSpy = spy(new Reception());

        Appointment appointment = new Appointment(tutorSpy, testAnimal, testService, 100.0);

        appointment.attach(tutorSpy);
        appointment.attach(vetSpy);
        appointment.attach(receptionSpy);

        appointment.getCurrentSituation().startCare(appointment);
        reset(tutorSpy, vetSpy, receptionSpy);

        appointment.getCurrentSituation().finalizeAppointment(appointment);

        verify(receptionSpy, times(1)).update(appointment, appointment);
        verifyNoInteractions(tutorSpy, vetSpy);

        assertEquals("Appointment finished.", receptionSpy.getLastNotification());
    }
}
