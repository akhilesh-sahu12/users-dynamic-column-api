# Dynamic Column Fetch REST API – Spring Boot

This project demonstrates a production-ready Spring Boot REST API that allows clients to fetch only the requested columns from a large PostgreSQL table (20M+ records).

The solution focuses on performance, clean architecture, and real-world backend design trade-offs. It includes both JPA Criteria API and JdbcTemplate implementations to highlight when and why each approach should be used.

## Key Features
- Dynamic column-based data retrieval via query parameters
- PostgreSQL integration with snake_case to camelCase mapping
- JdbcTemplate-based implementation for high-performance read operations
- JPA Criteria API implementation for comparison and learning purposes
- Input validation and allow-list based column security
- Pagination support (limit & offset)
- Clean separation of Controller, Service, and Repository layers
- Centralized exception handling
- Ready-to-use Postman collection for API testing

## Tech Stack
- Java 17
- Spring Boot
- JdbcTemplate & JPA (Hibernate)
- PostgreSQL
- Maven
- Postman

## API Example

## Design Rationale
For large, read-heavy datasets and reporting-style APIs, JdbcTemplate is preferred over ORM-based approaches due to lower overhead, better performance, and simpler debugging. JPA Criteria API is included to demonstrate ORM-based dynamic query construction and its trade-offs.

This project is intended to reflect real-world backend engineering practices rather than simple CRUD usage.
