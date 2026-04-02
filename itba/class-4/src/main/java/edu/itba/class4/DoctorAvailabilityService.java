package edu.itba.class4;

import edu.itba.class4.domain.Doctor;
import edu.itba.class4.domain.TimeSlot;

public interface DoctorAvailabilityService {
    boolean isDoctorAvailable(Doctor doctorId, TimeSlot timeSlot);
}
