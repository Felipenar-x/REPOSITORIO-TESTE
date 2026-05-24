# Ticket Workflow

## Main Flow

| Step | Actor | Action | Resulting status |
| --- | --- | --- | --- |
| 1 | Customer | Creates a ticket | OPEN |
| 2 | API Gateway | Validates request and identity | OPEN |
| 3 | Ticket Service | Stores ticket and publishes notification | OPEN |
| 4 | Operations Manager | Reviews queue and category | TRIAGED |
| 5 | Support Agent | Accepts ticket | IN_PROGRESS |
| 6 | Support Agent | Adds public or internal comments | IN_PROGRESS |
| 7 | Customer | Confirms solution | RESOLVED |
| 8 | Ticket Service | Closes ticket and records event | CLOSED |

## Exceptions

| Condition | Action | Status |
| --- | --- | --- |
| No agent available | Move ticket to waiting queue | WAITING_ASSIGNMENT |
| Customer rejects solution | Reopen ticket | REOPENED |
| SLA breach risk | Notify operations manager | ESCALATED |

