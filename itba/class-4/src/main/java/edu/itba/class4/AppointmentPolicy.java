package edu.itba.class4;

import edu.itba.class4.domain.TimeSlot;

import java.time.Duration;

public class AppointmentPolicy {

  public static final String INVALID_DURATION_REASON =
      "Appointment duration must be between 15 and 120 minutes";

  private static final Duration MIN_APPOINTMENT_DURATION = Duration.ofMinutes(15);
  private static final Duration MAX_APPOINTMENT_DURATION = Duration.ofMinutes(120);

  public boolean hasValidDuration(final TimeSlot desiredSlot) {
    final Duration requestedDuration = desiredSlot.duration();
    return requestedDuration.compareTo(MIN_APPOINTMENT_DURATION) >= 0
        && requestedDuration.compareTo(MAX_APPOINTMENT_DURATION) <= 0;
  }
}
