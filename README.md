# Ecommerce Sales Platform

A simple full-stack ecommerce demo using Java, Spring Boot, Spring Data JPA, H2 (dev) / MySQL (prod), Bootstrap and Fetch API.

Features
- Product catalog
- Client-side shopping cart (localStorage)
- Order submission and persistence

Run (Windows PowerShell)

1. Build:

   mvnw.cmd -q -DskipTests package

2. Run:

   mvnw.cmd spring-boot:run

Open http://localhost:8080 in your browser.

Notes
- Production: configure MySQL properties in `application.properties` or use external config.
- The app seeds sample products via `src/main/resources/data/import.sql` when using H2.
