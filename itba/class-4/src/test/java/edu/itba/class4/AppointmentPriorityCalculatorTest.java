package edu.itba.class4;

import edu.itba.class4.domain.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;

class AppointmentPriorityCalculatorTest {

  private final AppointmentPriorityCalculator appointmentPriorityCalculator = new AppointmentPriorityCalculator();

  @Test
  void testScoreForRoutineRegularGeneralMedicine() {
    final var request = appointmentRequest(
        PatientProfile.REGULAR,
        Speciality.GENERAL_MEDICINE,
        ClinicalPriority.ROUTINE
    );

    Assertions.assertEquals(10, appointmentPriorityCalculator.score(request));
  }

  @Test
  void testScoreForUrgentRegularCardiology() {
    final var request = appointmentRequest(
        PatientProfile.REGULAR,
        Speciality.CARDIOLOGY,
        ClinicalPriority.URGENT
    );

    Assertions.assertEquals(70, appointmentPriorityCalculator.score(request));
  }

  @Test
  void testScoreForEmergencyChronicCardiology() {
    final var request = appointmentRequest(
        PatientProfile.CHRONIC,
        Speciality.CARDIOLOGY,
        ClinicalPriority.EMERGENCY
    );

    Assertions.assertEquals(140, appointmentPriorityCalculator.score(request));
  }

  @Test
  void testScoreForEmergencyEmergencyOncology() {
    final var request = appointmentRequest(
        PatientProfile.EMERGENCY,
        Speciality.ONCOLOGY,
        ClinicalPriority.EMERGENCY
    );

    Assertions.assertEquals(170, appointmentPriorityCalculator.score(request));
  }

  @Test
  void testScoreForRoutineRegularDermatology() {
    final var request = appointmentRequest(
        PatientProfile.REGULAR,
        Speciality.DERMATOLOGY,
        ClinicalPriority.ROUTINE
    );

    Assertions.assertEquals(15, appointmentPriorityCalculator.score(request));
  }

  private AppointmentRequest appointmentRequest(
      final PatientProfile patientProfile,
      final Speciality speciality,
      final ClinicalPriority clinicalPriority
  ) {
    return new AppointmentRequest(
        new Patient(1, "John Doe", patientProfile),
        new Doctor("doc-1", speciality),
        new TimeSlot(LocalDateTime.of(2024, 6, 1, 10, 0), Duration.ofMinutes(30)),
        clinicalPriority
    );
  }
}
