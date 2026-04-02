# R2 - External service integration

1. The system must verify doctor availability against an external service before confirming an appointment.

## User story:
As a product owner, I want all appointments to be validated against an external system before confirmation to ensure doctor availability is real-time.

### Acceptance criteria:
1. Before scheduling, the system queries whether the doctor is available.
2. If the external service says the doctor is unavailable, reject the appointment.

### Toy server
You can use a simple toy server to simulate the external service. JSONPlaceholder (https://jsonplaceholder.typicode.com/users/{id})
* It has a /users/{id} endpoint that returns user data for IDs 1-10, and a 404 for IDs 11+.
* IDs 1-10 represent valid or available doctors
* IDs 11+ represent invalid/unavailable doctors

### Test examples:
1. Given mocked service returns true, When scheduling, Then appointment succeeds.
2. Given real JSONPlaceholder API, When doctor ID 1-10 is used, Then appointment succeeds.
3. Given real JSONPlaceholder API, When doctor ID 11+ is used, Then appointment fails.
