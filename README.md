✨ Features
👩‍💼 Admin	🏠 Resident
Manage residents and staff	View dues and print receipts
Create dues, or bill everyone at once	Raise and track complaints
Post notices and events	Book the clubhouse, gym, pool or lawn
Resolve complaints	Add visitors
Record visitor payments and parking	Change password
🧩 Architecture
React + Vite
Vite proxy
Auth :8081
societyhub_auth
Billing :8082
societyhub_billing
Community :8083
societyhub_community
Security :8084
societyhub_security

Each service follows Controller → Service → Repository → Entity layers.

🛠️ Tech stack
Layer	Technology
Frontend	React, Vite
Backend	Java 21, Spring Boot, Spring Data JPA (Hibernate)
Advanced Java	Servlet, JDBC and DAO (dues report)
Database	MySQL, one per service
Security	Signed login token, PBKDF2 password hashing, role checks
Tools	Maven, Git, GitHub Actions
🚀 Run on Windows

Requires Java 21, Maven, Node 20+ and MySQL 8.

In the MySQL command line, started in the project folder, run once: db/schema.sql, db/split-databases.sql, db/features.sql.
Create societyhub.properties in your user folder:
properties
db.password=your_mysql_password
admin.password=your_admin_password
token.secret=a_long_random_text_of_32_or_more_characters
Check the Java path in run-spring.ps1, then run:
powershell
powershell -ExecutionPolicy Bypass -File run-spring.ps1
Open http://localhost:5173 and log in as admin@example.com.
🔭 Future scope

Online payment gateway, API gateway, email notifications, Spring Security and automated tests.
