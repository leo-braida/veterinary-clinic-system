package com.veterinary;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StateTest {

    private final Tutor testTutor = new Tutor("Jane Doe", "jane@example.com", "555-1234");
    private final Animal testAnimal = new Animal("Max", "Dog", "Labrador");
    private final VeterinaryService testService = new VeterinaryService("Standard Consultation", 100.0);

    @Test
    public void testValidTransitionScheduledToInProgress() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        assertTrue(appointment.getCurrentSituation() instanceof ScheduledState);

        appointment.getCurrentSituation().startCare(appointment);
        assertTrue(appointment.getCurrentSituation() instanceof InProgressState);
    }

    @Test
    public void testValidTransitionScheduledToCanceled() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        assertTrue(appointment.getCurrentSituation() instanceof ScheduledState);

        appointment.getCurrentSituation().cancelAppointment(appointment);
        assertTrue(appointment.getCurrentSituation() instanceof CanceledState);
    }

    @Test
    public void testValidTransitionInProgressToFinalized() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        appointment.getCurrentSituation().startCare(appointment);
        assertTrue(appointment.getCurrentSituation() instanceof InProgressState);

        appointment.getCurrentSituation().finalizeAppointment(appointment);
        assertTrue(appointment.getCurrentSituation() instanceof FinalizedState);
    }

    @Test
    public void testInvalidTransitionScheduledToFinalizedThrowsException() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        assertThrows(IllegalStateException.class, () -> {
            appointment.getCurrentSituation().finalizeAppointment(appointment);
        });
    }

    @Test
    public void testInvalidTransitionInProgressToCanceledThrowsException() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        appointment.getCurrentSituation().startCare(appointment);
        assertThrows(IllegalStateException.class, () -> {
            appointment.getCurrentSituation().cancelAppointment(appointment);
        });
    }

    @Test
    public void testInvalidTransitionsFromFinalizedStateThrowExceptions() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        appointment.getCurrentSituation().startCare(appointment);
        appointment.getCurrentSituation().finalizeAppointment(appointment);
        assertTrue(appointment.getCurrentSituation() instanceof FinalizedState);

        assertThrows(IllegalStateException.class, () -> appointment.getCurrentSituation().startCare(appointment));
        assertThrows(IllegalStateException.class, () -> appointment.getCurrentSituation().finalizeAppointment(appointment));
        assertThrows(IllegalStateException.class, () -> appointment.getCurrentSituation().cancelAppointment(appointment));
    }

    @Test
    public void testInvalidTransitionsFromCanceledStateThrowExceptions() {
        Appointment appointment = new Appointment(testTutor, testAnimal, testService, 100.0);
        appointment.getCurrentSituation().cancelAppointment(appointment);
        assertTrue(appointment.getCurrentSituation() instanceof CanceledState);

        assertThrows(IllegalStateException.class, () -> appointment.getCurrentSituation().startCare(appointment));
        assertThrows(IllegalStateException.class, () -> appointment.getCurrentSituation().finalizeAppointment(appointment));
        assertThrows(IllegalStateException.class, () -> appointment.getCurrentSituation().cancelAppointment(appointment));
    }

    @Test
    public void testStateSingletons() {
        assertSame(ScheduledState.getInstance(), ScheduledState.getInstance());
        assertSame(InProgressState.getInstance(), InProgressState.getInstance());
        assertSame(FinalizedState.getInstance(), FinalizedState.getInstance());
        assertSame(CanceledState.getInstance(), CanceledState.getInstance());
    }

    @Test
    public void testVeterinaryServiceSingletons() {
        VeterinaryService general = VeterinaryService.getGeneralCheckUp();
        assertSame(general, VeterinaryService.getGeneralCheckUp());
        assertEquals(80.00, general.getBasePrice());
        assertEquals("Standard medical evaluation by a primary care veterinarian to diagnose and treat non-emergency illnesses, minor injuries or general heath concerns.", general.getDescription());

        VeterinaryService wellness = VeterinaryService.getWellnessExame();
        assertSame(wellness, VeterinaryService.getWellnessExame());
        assertEquals(60.00, wellness.getBasePrice());
        assertEquals("Comprehensive physical examination for healthy pets, including weight tracking, nutritional counseling, heart/lung auscultation, and preventative care planning.", wellness.getDescription());

        VeterinaryService vaccine = VeterinaryService.getCorePolyvalentVaccination();
        assertSame(vaccine, VeterinaryService.getCorePolyvalentVaccination());
        assertEquals(100.00, vaccine.getBasePrice());
        assertEquals("Administration of the annual core polyvalent vaccine (V10 for dogs or FVRCP for cats) and brief physical wellness check.", vaccine.getDescription());
    }

    @Test
    public void testAppointmentBuilder() {
        Appointment appointment = new Appointment.Builder(testTutor, testAnimal, testService).build();
        assertEquals(testTutor, appointment.getTutor());
        assertEquals(testAnimal, appointment.getAnimal());
        assertEquals(testService, appointment.getVeterinaryService());
        assertEquals(100.0, appointment.getBaseValue());

        Appointment customValueApp = new Appointment.Builder(testTutor, testAnimal, testService)
            .baseValue(150.0)
            .build();
        assertEquals(150.0, customValueApp.getBaseValue());

        assertThrows(IllegalArgumentException.class, () -> new Appointment.Builder(null, testAnimal, testService));
        assertThrows(IllegalArgumentException.class, () -> new Appointment.Builder(testTutor, null, testService));
        assertThrows(IllegalArgumentException.class, () -> new Appointment.Builder(testTutor, testAnimal, null));
    }
}
