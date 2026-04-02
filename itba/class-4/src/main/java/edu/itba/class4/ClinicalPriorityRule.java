package edu.itba.class4;

import edu.itba.class4.domain.AppointmentRequest;
import edu.itba.class4.domain.ClinicalPriority;

public class ClinicalPriorityRule implements PriorityRule {

  @Override
  public int score(final AppointmentRequest appointmentRequest) {
    return switch (appointmentRequest.clinicalPriority()) {
      case ROUTINE -> 10;
      case URGENT -> 50;
      case EMERGENCY -> 100;
    };
  }
}
