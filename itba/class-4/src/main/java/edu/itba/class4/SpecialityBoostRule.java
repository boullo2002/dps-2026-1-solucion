package edu.itba.class4;

import edu.itba.class4.domain.AppointmentRequest;
import edu.itba.class4.domain.Speciality;

public class SpecialityBoostRule implements PriorityRule {

  @Override
  public int score(final AppointmentRequest appointmentRequest) {
    return switch (appointmentRequest.doctor().speciality()) {
      case GENERAL_MEDICINE -> 0;
      case CARDIOLOGY -> 20;
      case DERMATOLOGY -> 5;
      case ONCOLOGY -> 30;
    };
  }
}
