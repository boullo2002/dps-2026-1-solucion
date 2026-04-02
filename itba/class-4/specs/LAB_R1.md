# R1 - Basic appointment creation

1. The system has four core concepts: Patient, Doctor, TimeSlot, and Appointment.
2. A Patient has an id and a profile (REGULAR, CHRONIC, EMERGENCY)
3. A Doctor has an id and a specialty GENERAL_MEDICINE, CARDIOLOGY, DERMATOLOGY, ONCOLOGY).
4. A TimeSlot has a start date-time and a duration.
5. An Appointment links exactly one Patient, one Doctor, and one TimeSlot, and has a unique appointment id.
6. A successfully created appointment starts in SCHEDULED status.
7. The scheduler receives an appointment request (patient, doctor, desired time slot).
8. If there is no overlap with existing scheduled appointments for the same doctor, the request must produce a scheduled appointment.
9. If there is overlap for the same doctor and time range, the request must be rejected.

## User story:
As an operator, I want to register an appointment when the doctor is available at the requested time.

### Acceptance criteria:
1. If there are no conflicts, the appointment is stored with SCHEDULED status.
2. The appointment is linked to the correct doctor.
3. A unique appointment identifier is generated.

### Test examples:
1. Given free doctor When requesting valid slot Then schedules.
2. Given a doctor When listing appointments Then new appointment is present.
