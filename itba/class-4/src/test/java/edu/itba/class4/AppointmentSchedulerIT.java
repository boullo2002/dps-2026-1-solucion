package edu.itba.class4;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import edu.itba.class4.domain.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import java.net.http.HttpClient;
import java.time.LocalDateTime;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class AppointmentSchedulerIT {

  @RegisterExtension
  static WireMockExtension wireMock = WireMockExtension.newInstance()
      .options(options().dynamicPort().usingFilesUnderClasspath("wiremock")).build();

  @Test
  void testAppointmentSchedulingWithExternalService() {
    // Given
    final var httpClient = HttpClient.newBuilder().build();
    final var availabilityService =
        new ExternalDoctorAvailabilityService(wireMock.baseUrl(), httpClient);

    final var patient = new Patient(1, "John Doe", PatientProfile.REGULAR);
    final var doctor = new Doctor("1", Speciality.GENERAL_MEDICINE);
    final var appointmentRequest = new AppointmentRequest(patient, doctor,
        new TimeSlot(LocalDateTime.now(), java.time.Duration.ofMinutes(30)), ClinicalPriority.ROUTINE);

    final var scheduler = new AppointmentScheduler(availabilityService);

    // When
    final var result = scheduler.schedule(appointmentRequest);

    // Then
    Assertions.assertInstanceOf(SchedulingResult.Scheduled.class, result);
  }

}
