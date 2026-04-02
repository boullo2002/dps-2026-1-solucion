package edu.itba.class4.domain;

public record Doctor(String id, Speciality speciality) {

    public Doctor {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cannot be null or blank");
        }
        if (speciality == null) {
            throw new IllegalArgumentException("speciality cannot be null");
        }
    }
}
