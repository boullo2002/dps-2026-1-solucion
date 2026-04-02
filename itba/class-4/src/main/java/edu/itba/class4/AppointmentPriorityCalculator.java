package edu.itba.class4;

import edu.itba.class4.domain.AppointmentRequest;

import java.util.List;
import java.util.Objects;

public class AppointmentPriorityCalculator {

  private final List<PriorityRule> priorityRules;

  public AppointmentPriorityCalculator() {
    this(List.of(
        new ClinicalPriorityRule(),
        new PatientProfileRule(),
        new SpecialityBoostRule()
    ));
  }

  AppointmentPriorityCalculator(final List<PriorityRule> priorityRules) {
    this.priorityRules = List.copyOf(Objects.requireNonNull(priorityRules, "priorityRules cannot be null"));
  }

  public int score(final AppointmentRequest appointmentRequest) {
    Objects.requireNonNull(appointmentRequest, "appointmentRequest cannot be null");
    return priorityRules.stream()
        .mapToInt(rule -> rule.score(appointmentRequest))
        .sum();
  }
}
