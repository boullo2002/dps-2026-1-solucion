# R4 - Clinical priority with preemption

1. Each appointment request carries a numeric priority score.
2. If a new request conflicts with an existing SCHEDULED appointment for the same doctor and the incoming priority is higher, the existing appointment is displaced.
3. The displaced appointment changes its status to REASSIGNED.
4. If the incoming priority is lower or equal, the new request is rejected.

## User story:
As triage staff, I want a higher-priority request to replace a lower-priority one when there is a time conflict.

### Acceptance criteria:
1. If incoming priority is higher, the scheduling result is PREEMPTED.
2. The displaced appointment changes to REASSIGNED.
3. If incoming priority is lower or equal, return REJECTED.

### Test examples:
1. Given conflict When incoming score is higher Then preempts existing appointment.
2. Given conflict When incoming score is equal Then keeps existing appointment.
3. Given conflict When incoming score is lower Then keeps existing appointment.
