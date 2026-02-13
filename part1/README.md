# TicketFlow - Part 1 (Baseline Release)

Spring Boot baseline for the TicketFlow Helpdesk app with:
- Login/logout
- Role-based access: `ADMIN`, `AGENT`, `USER`
- Ticket creation, list, details
- Field validation and error messages
- Success notifications
- Basic pagination

## Tech Stack
- Java 21
- Spring Boot 3
- Spring Security
- Spring Data JPA + H2
- Thymeleaf
- Selenium (test code scaffold)

## Run Application
```bash
cd /Users/srivallikanumuri/Documents/New\ project/ticketflow-part1
mvn spring-boot:run
```
Open: `http://localhost:8080/login`

## Default Users
- `admin / admin123`
- `agent / agent123`
- `user / user123`
- `user2 / user2123`

## Run Unit/Integration Tests
```bash
mvn test
```

## Run Selenium Tests
Start app first, then:
```bash
mvn -Dtest='**/selenium/*' -DfailIfNoTests=false -Dselenium.base-url=http://localhost:8080 test
```

For a slower visible demo run (example: 1200ms pause per step):
```bash
mvn -Dtest='**/selenium/*' -DfailIfNoTests=false -Dselenium.base-url=http://localhost:8080 -Dselenium.step-delay-ms=1200 test
```

## Deliverables Included (Part 1)
- Manual test cases: `/Users/srivallikanumuri/Documents/New project/ticketflow-part1/docs/part1-manual-test-cases.md`
- Selenium automation code: `/Users/srivallikanumuri/Documents/New project/ticketflow-part1/src/test/java/com/ticketflow/part1/selenium`
