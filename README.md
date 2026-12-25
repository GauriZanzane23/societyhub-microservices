# SocietyHub

Residential society management app with admin and resident views.

## Features
Maintenance and utility dues, complaints, notices, events, parking, visitor logs with payment receipts, and a staff directory.

## Tech stack
React, Vite, Java Servlets, JDBC, MySQL, Maven, Tomcat 10.1, GitHub Actions

## Microservices
| Service | Handles | Database |
|---|---|---|
| auth | login, residents | societyhub_auth |
| billing | dues | societyhub_billing |
| community | notices, events, complaints | societyhub_community |
| security | visitors, parking, staff | societyhub_security |

## Run on Windows
Create the databases, check the Tomcat and Java paths in run.ps1, then run:

    powershell -ExecutionPolicy Bypass -File run.ps1

First-time database setup: run db/schema.sql, db/upgrade-payments.sql if the payment columns are missing, then db/split-databases.sql.
