package edu.itba.class4;

import edu.itba.class4.domain.Appointment;
import edu.itba.class4.domain.AppointmentRequest;
import edu.itba.class4.domain.AppointmentStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class AppointmentScheduler {

  private final Map<String, List<Appointment>> appointments;
  private final DoctorAvailabilityService doctorAvailabilityService;
  private final AppointmentPolicy appointmentPolicy;
  private final AppointmentPriorityCalculator appointmentPriorityCalculator;
  private int sequence;

  public AppointmentScheduler(final DoctorAvailabilityService doctorAvailabilityService) {
    this(doctorAvailabilityService, new AppointmentPolicy(), new AppointmentPriorityCalculator());
  }

  public AppointmentScheduler(
      final DoctorAvailabilityService doctorAvailabilityService,
      final AppointmentPolicy appointmentPolicy
  ) {
    this(doctorAvailabilityService, appointmentPolicy, new AppointmentPriorityCalculator());
  }

  AppointmentScheduler(
      final DoctorAvailabilityService doctorAvailabilityService,
      final AppointmentPolicy appointmentPolicy,
      final AppointmentPriorityCalculator appointmentPriorityCalculator
  ) {
    this.appointments = new HashMap<>();
    this.doctorAvailabilityService = Objects.requireNonNull(
        doctorAvailabilityService,
        "doctorAvailabilityService cannot be null"
    );
    this.appointmentPolicy = Objects.requireNonNull(appointmentPolicy, "appointmentPolicy cannot be null");
    this.appointmentPriorityCalculator = Objects.requireNonNull(
        appointmentPriorityCalculator,
        "appointmentPriorityCalculator cannot be null"
    );
    this.sequence = 0;
  }

  public SchedulingResult schedule(AppointmentRequest apptRequest) {
    if (!appointmentPolicy.hasValidDuration(apptRequest.desiredSlot())) {
      return new SchedulingResult.Rejected(AppointmentPolicy.INVALID_DURATION_REASON);
    }

    if (!doctorAvailabilityService.isDoctorAvailable(apptRequest.doctor(), apptRequest.desiredSlot())) {
      return new SchedulingResult.Rejected("Doctor %s is not available at the desired time slot".formatted(apptRequest
          .doctor()
          .id()));
    }

    final var conflictedAppointment = findScheduledConflict(apptRequest);
    if (conflictedAppointment.isPresent()) {
      return resolveConflict(apptRequest, conflictedAppointment.get());
    }

    final var appointment = createAppointment(apptRequest);
    appointments.computeIfAbsent(apptRequest.doctor().id(),
            _ -> new java.util.ArrayList<>())
        .add(appointment);
    return new SchedulingResult.Scheduled(appointment);

  }

  private Optional<Appointment> findScheduledConflict(final AppointmentRequest apptRequest) {
    return appointments.getOrDefault(apptRequest.doctor().id(), List.of())
        .stream()
        .filter(existingAppointment -> existingAppointment.status() == AppointmentStatus.SCHEDULED)
        .filter(existingAppointment -> existingAppointment.slot().overlaps(apptRequest.desiredSlot()))
        .findFirst();
  }

  private SchedulingResult resolveConflict(final AppointmentRequest incomingRequest, final Appointment conflictedAppointment) {
    final int incomingPriorityScore = appointmentPriorityCalculator.score(incomingRequest);
    if (incomingPriorityScore <= conflictedAppointment.priorityScore()) {
      return new SchedulingResult.Rejected("Incoming appointment priority is not high enough to preempt the current one");
    }

    final var updatedAppointments = appointments.get(incomingRequest.doctor().id());
    final int conflictedIndex = updatedAppointments.indexOf(conflictedAppointment);
    final var reassignedAppointment = new Appointment(
        conflictedAppointment.id(),
        conflictedAppointment.patient(),
        conflictedAppointment.doctor(),
        conflictedAppointment.slot(),
        AppointmentStatus.REASSIGNED,
        conflictedAppointment.priorityScore()
    );
    updatedAppointments.set(conflictedIndex, reassignedAppointment);

    final var preemptingAppointment = createAppointment(incomingRequest);
    updatedAppointments.add(preemptingAppointment);
    return new SchedulingResult.Preempted(preemptingAppointment, reassignedAppointment);
  }

  private Appointment createAppointment(AppointmentRequest apptRequest) {
    final int priorityScore = appointmentPriorityCalculator.score(apptRequest);
    return new Appointment(
        nextId(),
        apptRequest.patient(),
        apptRequest.doctor(),
        apptRequest.desiredSlot(),
        AppointmentStatus.SCHEDULED,
        priorityScore
    );
  }

  private String nextId() {
    sequence++;
    return "APT-%04d".formatted(sequence);
  }
}
