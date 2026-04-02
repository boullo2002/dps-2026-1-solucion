package edu.itba.class4;

import edu.itba.class4.domain.AppointmentRequest;
import edu.itba.class4.domain.PatientProfile;

public class PatientProfileRule implements PriorityRule {

  @Override
  public int score(final AppointmentRequest appointmentRequest) {
    return switch (appointmentRequest.patient().profile()) {
      case REGULAR -> 0;
      case CHRONIC -> 20;
      case EMERGENCY -> 40;
    };
  }
}
