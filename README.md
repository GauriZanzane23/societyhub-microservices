<div align="center">

# SocietyHub
### Smart management for residential societies

![React](https://img.shields.io/badge/React-18-61DAFB?logo=react&logoColor=black)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F?logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)

</div>

---

## Features

| Admin | Resident |
|---|---|
| Manage residents and staff | View dues and print receipts |
| Bill all residents at once | Raise and track complaints |
| Post notices and events | Book clubhouse, gym, pool or lawn |
| Record visitor payments and parking | Add visitors and change password |

## Architecture

```mermaid
flowchart LR
  UI[React + Vite] --> P{Vite proxy}
  P --> A[Auth 8081] --> DA[(auth DB)]
  P --> B[Billing 8082] --> DB[(billing DB)]
  P --> C[Community 8083] --> DC[(community DB)]
  P --> S[Security 8084] --> DS[(security DB)]
```

## Tech Stack

| Layer | Technology |
|---|---|
| Frontend | React, Vite |
| Backend | Java 21, Spring Boot, Spring Data JPA, Hibernate |
| Advanced Java | Servlet, JDBC, DAO |
| Database | MySQL, one per service |
| Tools | Maven, Git, GitHub Actions |

## Run on Windows

1. Create the databases: `db/schema.sql`, `db/split-databases.sql`, `db/features.sql`
2. Set `db.password`, `admin.password` and `token.secret` in `societyhub.properties` in your user folder
3. Run `powershell -ExecutionPolicy Bypass -File run-spring.ps1`
4. Open http://localhost:5173
