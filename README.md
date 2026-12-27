# SocietyHub
Residential society management with admin and resident views.

**Stack:** React, Vite, Java 21, Spring Boot, Spring Data JPA (Hibernate), Servlet and JDBC (dues report), MySQL, Maven, GitHub Actions.

**Services:** auth 8081, billing 8082, community 8083, security 8084, each with its own database.

**Run on Windows:** create the databases (scripts in `db`), set up `societyhub.properties` in your user folder, then:

    powershell -ExecutionPolicy Bypass -File run-spring.ps1
