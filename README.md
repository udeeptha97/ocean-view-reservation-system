# Ocean View Reservation System (Maven + Spring Boot)

This project is a simple **Room Reservation System** built with:
- Maven
- Spring Boot (Web + Thymeleaf UI)
- H2 database (file-based)
- JPA/Hibernate

## Default Login
- Username: **admin**
- Password: **admin123**

## Run
### Option A: Run from IntelliJ IDEA
1. Open the project folder in IntelliJ.
2. Wait until Maven finishes downloading dependencies.
3. Open `OceanViewReservationApplication.java` and click **Run**.

### Option B: Run from terminal
```bash
mvn spring-boot:run
```

Then open:
- http://localhost:8080/login

## H2 Console (Optional)
- http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/oceanviewdb`
- Username: `sa`
- Password: (empty)
