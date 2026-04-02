# R5 - Clinical priority with preemption  

1. There are 3 known priority rules `ClinicalPriorityRule`, `PatientProfileRule`, and `SpecialityBoostRule`.
2. `ClinicalPriority` can be ROUTINE, URGENT, EMERGENCY.
3. The actual priority score of an appointment request is the sum of the scored rules.

### Priority rule values

| Rule | Value | Score |
| --- | --- | ---: |
| `ClinicalPriorityRule` | `ROUTINE` | 10 |
| `ClinicalPriorityRule` | `URGENT` | 50 |
| `ClinicalPriorityRule` | `EMERGENCY` | 100 |
| `PatientProfileRule` | `REGULAR` | 0 |
| `PatientProfileRule` | `CHRONIC` | 20 |
| `PatientProfileRule` | `EMERGENCY` | 40 |
| `SpecialityBoostRule` | `GENERAL_MEDICINE` | 0 |
| `SpecialityBoostRule` | `CARDIOLOGY` | 20 |
| `SpecialityBoostRule` | `DERMATOLOGY` | 5 |
| `SpecialityBoostRule` | `ONCOLOGY` | 30 |

Total priority score = `ClinicalPriorityRule + PatientProfileRule + SpecialityBoostRule`.

## User story:
As triage staff, I want a higher-priority request to replace a lower-priority one, applying the existing rules, one when there is a time conflict.

### Acceptance criteria:
1. The incoming priority score is computed as `ClinicalPriorityRule + PatientProfileRule + SpecialityBoostRule` using the table values.
2. If the incoming computed score is higher than the conflicting scheduled appointment, the scheduling result is `PREEMPTED`.
3. When preemption occurs, the displaced appointment changes to `REASSIGNED`.
4. If the incoming computed score is lower or equal, return `REJECTED`.

### Test examples:
1. Given conflict with existing score `70` (`URGENT=50 + REGULAR=0 + CARDIOLOGY=20`) and incoming score `130` (`EMERGENCY=100 + CHRONIC=20 + CARDIOLOGY=20`) When scheduling Then result is `PREEMPTED` and existing appointment becomes `REASSIGNED`.
2. Given conflict with existing score `70` (`URGENT=50 + REGULAR=0 + CARDIOLOGY=20`) and incoming score `70` (`URGENT=50 + CHRONIC=20 + GENERAL_MEDICINE=0`) When scheduling Then result is `REJECTED` and existing appointment remains scheduled.
3. Given conflict with existing score `130` (`EMERGENCY=100 + CHRONIC=20 + CARDIOLOGY=20`) and incoming score `55` (`URGENT=50 + REGULAR=0 + DERMATOLOGY=5`) When scheduling Then result is `REJECTED` and existing appointment remains scheduled.
