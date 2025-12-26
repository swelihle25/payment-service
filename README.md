# Payment Service

The **Payment Service** is a Spring Boot microservice responsible for handling payment processing and transaction management within the MzansiFleet platform. It provides APIs to initiate, track, and validate payments.

---

## 📦 Tech Stack

* Java 8
* Spring Boot 2.x
* Hibernate ORM 5.6.x (latest **javax** line)
* Hibernate Validator 6.x (latest support of **javax**.validation in Springboot 2.x, Springboot 3.x and upward provides support for **jakarta**.validation.*)
* Mappers pattern: **Builder** pattern
* Maven
* PostgreSQL
* Docker (optional for containerization)
* AWS hosted (Application and Database)

---

## 🚀 Getting Started

### Prerequisites

* JDK 8
* Maven 3.6+
* PostgreSQL (running locally or via Docker)

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

Application will be available at:

```
http://localhost:8080
```

---

## ⚙️ Configuration

Key configuration i
