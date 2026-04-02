# R3 - Valid duration

1. Appointments must have a duration of at least 15 minutes and at most 120 minutes.

## User story:
As an operator, I want to reject invalid-duration requests to keep the schedule consistent.

### Acceptance criteria:
1. Duration below 15 minutes: reject.
2. Duration above 120 minutes: reject.

### Test examples:
1. Given duration of 10 minutes When scheduling Then request is rejected.
2. Given duration of 180 minutes When scheduling Then request is rejected.
