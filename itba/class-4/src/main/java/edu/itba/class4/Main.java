package edu.itba.class4;

import edu.itba.class4.domain.*;

import java.net.http.HttpClient;
import java.time.Duration;
import java.time.LocalDateTime;

public class Main {
  static void main(String... args) {
    final var doctorAvailabilityService = new ExternalDoctorAvailabilityService("https://jsonplaceholder.typicode.com",
        HttpClient.newBuilder().build());
    final var appointmentScheduler = new AppointmentScheduler(doctorAvailabilityService);
    final var patient = new Patient(1, "John Doe", PatientProfile.REGULAR);
    final var doctor = new Doctor("1", Speciality.GENERAL_MEDICINE);
    final var appointmentRequest = new AppointmentRequest(
        patient,
        doctor,
        new TimeSlot(LocalDateTime.now(), Duration.ofHours(1)),
        ClinicalPriority.ROUTINE
    );
    final var result = appointmentScheduler.schedule(appointmentRequest);
    if (result instanceof SchedulingResult.Scheduled(Appointment appointment)) {
      IO.println("Appointment scheduled for " + appointment
          .patient()
          .name() + " with doctor " + appointment.doctor().id());
    } else if (result instanceof SchedulingResult.Preempted(Appointment incomingAppointment,
                                                            Appointment displacedAppointment)) {
      IO.println("Appointment preempted. Incoming patient: " + incomingAppointment.patient().name()
          + ", displaced patient: " + displacedAppointment.patient().name());
    } else if (result instanceof SchedulingResult.Rejected(String reason)) {
      IO.println("Appointment rejected: " + reason);
    }
  }
}
