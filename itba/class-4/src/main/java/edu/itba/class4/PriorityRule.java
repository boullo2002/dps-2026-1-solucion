package edu.itba.class4;

import edu.itba.class4.domain.AppointmentRequest;

public interface PriorityRule {
  int score(AppointmentRequest appointmentRequest);
}
