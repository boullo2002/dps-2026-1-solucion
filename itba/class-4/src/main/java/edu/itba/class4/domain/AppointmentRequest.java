package edu.itba.class4.domain;

import java.util.Objects;

public record AppointmentRequest(
        Patient patient,
        Doctor doctor,
        TimeSlot desiredSlot,
        ClinicalPriority clinicalPriority
) {

    public AppointmentRequest {
        Objects.requireNonNull(patient, "patient cannot be null");
        Objects.requireNonNull(doctor, "doctor cannot be null");
        Objects.requireNonNull(desiredSlot, "desiredSlot cannot be null");
        Objects.requireNonNull(clinicalPriority, "clinicalPriority cannot be null");
    }
}
