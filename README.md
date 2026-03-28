# Spring Boot Loan Management System

A REST API for managing loan applications built with Spring Boot, Spring Data JPA, and PostgreSQL.

## Tech Stack
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- PostgreSQL
- Maven

## Features
- Submit a new loan application
- View all loan applications
- View loan by ID
- Approve / Reject a loan

## Business Rules
- Loan amount must be between ₹1 and ₹50,00,000
- Applicant cannot apply again if they already have a PENDING loan
- Custom exceptions with global exception handler

## API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| POST | /loans | Create a new loan |
| GET | /loans | Get all loans |
| GET | /loans/{id} | Get loan by ID |
| PUT | /loans/{id}/status | Approve or Reject loan |

## Author
**Ankush Kumar** — ABES Engineering College, Ghaziabad
