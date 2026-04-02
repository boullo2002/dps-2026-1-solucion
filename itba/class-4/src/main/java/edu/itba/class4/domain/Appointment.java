package edu.itba.class4.domain;

import java.util.Objects;

public record Appointment(
        String id,
        Patient patient,
        Doctor doctor,
        TimeSlot slot,
        AppointmentStatus status,
        int priorityScore
) {

    public Appointment {
        Objects.requireNonNull(id, "id cannot be null");
        Objects.requireNonNull(patient, "patient cannot be null");
        Objects.requireNonNull(doctor, "doctor cannot be null");
        Objects.requireNonNull(slot, "slot cannot be null");
        Objects.requireNonNull(status, "status cannot be null");
        if (priorityScore < 0) {
            throw new IllegalArgumentException("priorityScore cannot be negative");
        }
    }

}
