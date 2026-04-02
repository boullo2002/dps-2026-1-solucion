package edu.itba.class4;

import edu.itba.class4.domain.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class AppointmentSchedulerTest {

  @Test
  void testSchedulingSuccessful() {
    final var apptRequest = new AppointmentRequest(
        new Patient(1, "John Doe", PatientProfile.REGULAR),
        new Doctor("doc-1", Speciality.GENERAL_MEDICINE),
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 0), Duration.ofMinutes(30)),
        ClinicalPriority.ROUTINE
    );

    final var availabilityService = mock(DoctorAvailabilityService.class);
    when(availabilityService.isDoctorAvailable(any(), any())).thenReturn(true);

    final var scheduler = new AppointmentScheduler(availabilityService);
    final var result = scheduler.schedule(apptRequest);

    Assertions.assertInstanceOf(SchedulingResult.Scheduled.class, result);
    final var scheduledResult = (SchedulingResult.Scheduled) result;
    Assertions.assertEquals("John Doe", scheduledResult.appointment().patient().name());
    Assertions.assertEquals("doc-1", scheduledResult.appointment().doctor().id());
  }

  @Test
  void testSchedulingRejectedWhenDurationBelowMinimum() {
    final var apptRequest = new AppointmentRequest(
        new Patient(1, "John Doe", PatientProfile.REGULAR),
        new Doctor("doc-1", Speciality.GENERAL_MEDICINE),
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 0), Duration.ofMinutes(10)),
        ClinicalPriority.ROUTINE
    );

    final var availabilityService = mock(DoctorAvailabilityService.class);
    final var scheduler = new AppointmentScheduler(availabilityService);

    final var result = scheduler.schedule(apptRequest);

    Assertions.assertInstanceOf(SchedulingResult.Rejected.class, result);
    final var rejectedResult = (SchedulingResult.Rejected) result;
    Assertions.assertEquals(AppointmentPolicy.INVALID_DURATION_REASON, rejectedResult.reason());
    verifyNoInteractions(availabilityService);
  }

  @Test
  void testSchedulingRejectedWhenDurationAboveMaximum() {
    final var apptRequest = new AppointmentRequest(
        new Patient(1, "John Doe", PatientProfile.REGULAR),
        new Doctor("doc-1", Speciality.GENERAL_MEDICINE),
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 0), Duration.ofMinutes(180)),
        ClinicalPriority.ROUTINE
    );

    final var availabilityService = mock(DoctorAvailabilityService.class);
    final var scheduler = new AppointmentScheduler(availabilityService);

    final var result = scheduler.schedule(apptRequest);

    Assertions.assertInstanceOf(SchedulingResult.Rejected.class, result);
    final var rejectedResult = (SchedulingResult.Rejected) result;
    Assertions.assertEquals(AppointmentPolicy.INVALID_DURATION_REASON, rejectedResult.reason());
    verifyNoInteractions(availabilityService);
  }

  @Test
  void testSchedulingPreemptedWhenIncomingPriorityIsHigher() {
    final var doctor = new Doctor("doc-1", Speciality.CARDIOLOGY);
    final var existingRequest = new AppointmentRequest(
        new Patient(1, "John Doe", PatientProfile.REGULAR),
        doctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 0), Duration.ofMinutes(30)),
        ClinicalPriority.URGENT
    );
    final var incomingRequest = new AppointmentRequest(
        new Patient(2, "Jane Roe", PatientProfile.CHRONIC),
        doctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 15), Duration.ofMinutes(30)),
        ClinicalPriority.EMERGENCY
    );

    final var availabilityService = mock(DoctorAvailabilityService.class);
    when(availabilityService.isDoctorAvailable(any(), any())).thenReturn(true);

    final var scheduler = new AppointmentScheduler(availabilityService);
    scheduler.schedule(existingRequest);
    final var result = scheduler.schedule(incomingRequest);

    Assertions.assertInstanceOf(SchedulingResult.Preempted.class, result);
    final var preemptedResult = (SchedulingResult.Preempted) result;
    Assertions.assertEquals(AppointmentStatus.SCHEDULED, preemptedResult.incomingAppointment().status());
    Assertions.assertEquals(AppointmentStatus.REASSIGNED, preemptedResult.displacedAppointment().status());
    Assertions.assertEquals("Jane Roe", preemptedResult.incomingAppointment().patient().name());
    Assertions.assertEquals("John Doe", preemptedResult.displacedAppointment().patient().name());
    Assertions.assertEquals(70, preemptedResult.displacedAppointment().priorityScore());
    Assertions.assertEquals(140, preemptedResult.incomingAppointment().priorityScore());
  }

  @Test
  void testSchedulingRejectedWhenIncomingPriorityIsEqual() {
    final var existingDoctor = new Doctor("doc-1", Speciality.CARDIOLOGY);
    final var incomingDoctor = new Doctor("doc-1", Speciality.GENERAL_MEDICINE);
    final var existingRequest = new AppointmentRequest(
        new Patient(1, "John Doe", PatientProfile.REGULAR),
        existingDoctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 0), Duration.ofMinutes(30)),
        ClinicalPriority.URGENT
    );
    final var incomingRequest = new AppointmentRequest(
        new Patient(2, "Jane Roe", PatientProfile.CHRONIC),
        incomingDoctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 15), Duration.ofMinutes(30)),
        ClinicalPriority.URGENT
    );

    final var availabilityService = mock(DoctorAvailabilityService.class);
    when(availabilityService.isDoctorAvailable(any(), any())).thenReturn(true);

    final var scheduler = new AppointmentScheduler(availabilityService);
    scheduler.schedule(existingRequest);
    final var result = scheduler.schedule(incomingRequest);

    Assertions.assertInstanceOf(SchedulingResult.Rejected.class, result);

    final var higherPriorityRequest = new AppointmentRequest(
        new Patient(3, "Rick Poe", PatientProfile.EMERGENCY),
        existingDoctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 10), Duration.ofMinutes(30)),
        ClinicalPriority.EMERGENCY
    );
    final var followUpResult = scheduler.schedule(higherPriorityRequest);

    Assertions.assertInstanceOf(SchedulingResult.Preempted.class, followUpResult);
    final var preemptedResult = (SchedulingResult.Preempted) followUpResult;
    Assertions.assertEquals("John Doe", preemptedResult.displacedAppointment().patient().name());
    Assertions.assertEquals(AppointmentStatus.REASSIGNED, preemptedResult.displacedAppointment().status());
  }

  @Test
  void testSchedulingRejectedWhenIncomingPriorityIsLower() {
    final var existingDoctor = new Doctor("doc-1", Speciality.CARDIOLOGY);
    final var incomingDoctor = new Doctor("doc-1", Speciality.DERMATOLOGY);
    final var existingRequest = new AppointmentRequest(
        new Patient(1, "John Doe", PatientProfile.CHRONIC),
        existingDoctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 0), Duration.ofMinutes(30)),
        ClinicalPriority.EMERGENCY
    );
    final var incomingRequest = new AppointmentRequest(
        new Patient(2, "Jane Roe", PatientProfile.REGULAR),
        incomingDoctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 15), Duration.ofMinutes(30)),
        ClinicalPriority.URGENT
    );

    final var availabilityService = mock(DoctorAvailabilityService.class);
    when(availabilityService.isDoctorAvailable(any(), any())).thenReturn(true);

    final var scheduler = new AppointmentScheduler(availabilityService);
    scheduler.schedule(existingRequest);
    final var result = scheduler.schedule(incomingRequest);

    Assertions.assertInstanceOf(SchedulingResult.Rejected.class, result);

    final var higherPriorityRequest = new AppointmentRequest(
        new Patient(3, "Rick Poe", PatientProfile.EMERGENCY),
        existingDoctor,
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 10), Duration.ofMinutes(30)),
        ClinicalPriority.EMERGENCY
    );
    final var followUpResult = scheduler.schedule(higherPriorityRequest);

    Assertions.assertInstanceOf(SchedulingResult.Preempted.class, followUpResult);
    final var preemptedResult = (SchedulingResult.Preempted) followUpResult;
    Assertions.assertEquals("John Doe", preemptedResult.displacedAppointment().patient().name());
    Assertions.assertEquals(AppointmentStatus.REASSIGNED, preemptedResult.displacedAppointment().status());
  }
}
