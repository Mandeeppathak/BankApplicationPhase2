# 🏦 Banking Application (Phase 2 - JDBC)

This Phase 2 upgrade replaces in-memory storage with a simple JDBC-backed persistence layer.
The project defaults to **SQLite** (no external DB setup needed).

## What's included
- JDBC implementation `BankManagerJDBC` for account management.
- `DBConnection` utility (defaults to `jdbc:sqlite:bank.db`).
- SQL schema: `sql/create_tables.sql`.
- Instructions to run with **SQLite** or **MySQL** (if you prefer MySQL/MariaDB).

## Quick start (SQLite) - easiest
1. Make sure your Java project includes the SQLite JDBC driver.
   - Maven dependency (example):
     ```xml
     <dependency>
       <groupId>org.xerial</groupId>
       <artifactId>sqlite-jdbc</artifactId>
       <version>3.36.0.3</version>
     </dependency>
     ```
   - Or download the `sqlite-jdbc` JAR and add it to your project's classpath.
2. Run the SQL script present in `sql/create_tables.sql` once to create the tables.
   - For SQLite you can also let the program create the file `bank.db` automatically; but running the script using the `sqlite3` shell is recommended:
     ```bash
     sqlite3 bank.db < sql/create_tables.sql
     ```
3. Run `Main.java` from your IDE. The program will connect to `bank.db` in the project root.

## Quick start (MySQL) - alternative
1. Create a database (example: `bankdb`) and run the SQL in `sql/create_tables.sql` (you may need to change `AUTOINCREMENT` to `AUTO_INCREMENT`).
2. Update the connection constants in `src/db/DBConnection.java` with your MySQL `URL`, `USER`, and `PASSWORD`.
3. Add the MySQL connector dependency to your project (e.g., `mysql:mysql-connector-java:8.0.x`).
4. Run `Main.java`.

## Notes & Improvements
- This Phase keeps the same object model (`Account`, `SavingsAccount`, `Transaction`) and uses JDBC for persistence.
- You can further refactor by adding a DAO layer, connection pooling (HikariCP), and proper exception handling.
- Phase 3 would migrate to JPA/Hibernate for ORM.

© 2025 Mandeep Pathak
