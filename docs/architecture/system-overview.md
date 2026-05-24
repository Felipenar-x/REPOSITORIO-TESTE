# Support Desk Lite - System Overview

## Context

Support Desk Lite is a small help desk system used by customers, support
agents, operation managers and administrators.

## Components

| Component | Kind | Responsibility | Talks to |
| --- | --- | --- | --- |
| Web Portal | Frontend | Ticket creation, ticket timeline and dashboard | API Gateway |
| API Gateway | Backend API | Authentication, rate limit and request routing | Ticket Service |
| Ticket Service | Domain Service | Ticket lifecycle, assignment and SLA state | PostgreSQL, Redis, Notification Worker |
| Notification Worker | Async Worker | Email and webhook delivery | Email Provider, PostgreSQL |
| Reporting Job | Batch Job | Daily SLA summaries | PostgreSQL, Object Storage |
| PostgreSQL | Database | Users, tickets, comments, events and notifications | Ticket Service |
| Redis | Cache/Queue | Short-lived cache and async notification queue | Ticket Service, Notification Worker |
| Email Provider | External System | Sends email messages to users | Notification Worker |

## Data Flow

1. A customer opens a ticket in the Web Portal.
2. The Web Portal sends the request to the API Gateway.
3. The API Gateway forwards the command to the Ticket Service.
4. The Ticket Service writes the ticket to PostgreSQL.
5. The Ticket Service publishes a notification job in Redis.
6. The Notification Worker consumes the job and sends email through the Email Provider.
7. The Reporting Job reads PostgreSQL and writes SLA exports to Object Storage.

## Deployment Units

| Unit | Runtime | Scale |
| --- | --- | --- |
| web-portal | Static SPA | CDN edge |
| api-gateway | Container | 2 replicas |
| ticket-service | Container | 3 replicas |
| notification-worker | Container | 2 replicas |
| reporting-job | Scheduled container | Daily |

