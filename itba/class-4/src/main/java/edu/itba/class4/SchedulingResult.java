package edu.itba.class4;

import edu.itba.class4.domain.Appointment;

public sealed interface SchedulingResult permits SchedulingResult.Scheduled, SchedulingResult.Preempted, SchedulingResult.Rejected {

    record Scheduled(Appointment appointment) implements SchedulingResult {
    }

    record Preempted(Appointment incomingAppointment, Appointment displacedAppointment) implements SchedulingResult {
    }

    record Rejected(String reason) implements SchedulingResult {
    }
}
