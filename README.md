# Student Management System (Java + MySQL)

A console application that connects Java to MySQL using JDBC.

## Features
- Add, list, update and delete student records
- PreparedStatement queries to prevent SQL injection
- Database login read from environment variables

## Requirements
- JDK 11 or newer
- MySQL Server 8
- MySQL Connector/J (download the .jar from https://dev.mysql.com/downloads/connector/j/)

## Run
1. Create the database: `mysql -u root -p < sql/schema.sql`
2. Copy the connector jar into this folder and rename it `mysql-connector-j.jar`
3. Set your password
   - Windows (Command Prompt): `set DB_PASSWORD=yourpassword`
   - Linux/macOS: `export DB_PASSWORD=yourpassword`
4. Compile: `javac -d out src/StudentManagement.java`
5. Run
   - Windows: `java -cp "out;mysql-connector-j.jar" StudentManagement`
   - Linux/macOS: `java -cp out:mysql-connector-j.jar StudentManagement`
