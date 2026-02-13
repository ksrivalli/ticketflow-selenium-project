# TicketFlow Part 1 - Manual Test Cases

## Authentication

| ID | Scenario | Steps | Expected Result |
|---|---|---|---|
| P1-AUTH-01 | Valid login | Open `/login`; enter valid user credentials; submit | User lands on ticket list page |
| P1-AUTH-02 | Invalid login | Enter invalid password; submit | Error message shown: invalid credentials |
| P1-AUTH-03 | Logout | Click logout from ticket list | Redirect to login with logout success message |

## Role-Based Access

| ID | Scenario | Steps | Expected Result |
|---|---|---|---|
| P1-RBAC-01 | USER can create ticket | Login as `user`; open new ticket page | Create form is accessible |
| P1-RBAC-02 | AGENT blocked from create page | Login as `agent`; open `/tickets/new` | Access denied page is shown |
| P1-RBAC-03 | Unauthorized ticket details access | Login as `user`; open ticket ID created by `user2` | Access denied page is shown |

## Ticket Management

| ID | Scenario | Steps | Expected Result |
|---|---|---|---|
| P1-TKT-01 | Create ticket with valid data | Fill title/description/category/priority; submit | Success notification appears; ticket listed |
| P1-TKT-02 | View ticket list | Login and open `/tickets` | Table shows tickets with key attributes |
| P1-TKT-03 | View ticket detail | Click `View` for a ticket | Detail page shows full ticket attributes |
| P1-TKT-04 | Pagination works | Create enough tickets for >1 page, click next/previous | Correct page navigation and records |

## Validation and UI

| ID | Scenario | Steps | Expected Result |
|---|---|---|---|
| P1-VAL-01 | Required field validation | Submit create form empty | Field-level validation errors for all required fields |
| P1-UI-01 | Success notification | Create ticket successfully | Success message displayed on list page |
| P1-UI-02 | Error message style | Trigger validation errors | Errors shown with distinct styling |
