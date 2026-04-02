package edu.itba.class4;

import edu.itba.class4.domain.TimeSlot;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;

class AppointmentPolicyTest {

  private final AppointmentPolicy appointmentPolicy = new AppointmentPolicy();

  @Test
  void testValidDurationAtLowerBoundary() {
    final var desiredSlot = new TimeSlot(
        LocalDateTime.of(2024, 6, 1, 10, 0),
        Duration.ofMinutes(15)
    );

    Assertions.assertTrue(appointmentPolicy.hasValidDuration(desiredSlot));
  }

  @Test
  void testValidDurationAtUpperBoundary() {
    final var desiredSlot = new TimeSlot(
        LocalDateTime.of(2024, 6, 1, 10, 0),
        Duration.ofMinutes(120)
    );

    Assertions.assertTrue(appointmentPolicy.hasValidDuration(desiredSlot));
  }

  @Test
  void testInvalidDurationBelowMinimum() {
    final var desiredSlot = new TimeSlot(
        LocalDateTime.of(2024, 6, 1, 10, 0),
        Duration.ofMinutes(10)
    );

    Assertions.assertFalse(appointmentPolicy.hasValidDuration(desiredSlot));
  }

  @Test
  void testInvalidDurationAboveMaximum() {
    final var desiredSlot = new TimeSlot(
        LocalDateTime.of(2024, 6, 1, 10, 0),
        Duration.ofMinutes(180)
    );

    Assertions.assertFalse(appointmentPolicy.hasValidDuration(desiredSlot));
  }
}
