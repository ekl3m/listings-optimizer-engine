# Allegro Listings Optimizer Engine

A high-performance, corporate-ready Java 21 backend microservice built with Spring Boot 3. The engine is engineered to handle core e-commerce listing operations: real-time offer status activation, rigorous price validations, and thread-safe discount calculations.

## 🚀 Key Engineering & Architecture Features

* **Rich Domain Model (DDD Approach):** The core `ListingOffer` entity is strictly immutable (`final` fields) to completely eliminate race conditions in a highly concurrent environment. State transitions use defensive, evolutionary wither methods (`withChangedPrice`).
* **Exact Financial Precision:** Absolute ban on floating-point types (`double`/`float`) for monetary values. All pricing calculations are backed by `java.math.BigDecimal` using string-based constructors and `compareTo()` logical comparisons to preserve absolute precision.
* **Global Exception Shield:** Implemented a unified error handling strategy via `@RestControllerAdvice` (`GlobalExceptionHandler`). It intercepts business and validation exceptions, mapping them to standard JSON formats while masking raw stack traces to prevent *Information Disclosure* vulnerabilities.
* **Thread-Safe In-Memory Storage:** The infrastructure layer simulates high-scale production memory mechanics using `ConcurrentHashMap` to safely orchestrate parallel read/write web threads executed by the embedded Tomcat server.
* **Strict Enterprise Validation:** Incoming HTTP payloads are evaluated at the boundary using `jakarta.validation` constraints (`@Valid`, `@DecimalMin`), offloading broken requests instantly before waking up core business services.
* **Isolated Unit Testing Layer:** Written in BDD (*Given-When-Then*) style leveraging JUnit 5 and Mockito. Architecture dependencies are fully isolated through Constructor Injection, enabling lightning-fast execution without heavy Spring Context overhead (`@SpringBootTest`).

## 🛠️ Tech Stack

* **Language:** Java 21 (Records, Pattern Matching, Stream API)
* **Framework:** Spring Boot 3.2.4 (Web, Validation)
* **Build Tool:** Maven 3
* **Testing:** JUnit 5, Mockito
* **Boilerplate Reduction:** Project Lombok (`@Slf4j`, `@RequiredArgsConstructor`)

## ⚡ Getting Started

### Prerequisites
* JDK 21 or higher
* Maven 3

### Compilation & Build
To clean compilation artifacts and package the application into a standalone corporate-ready JAR execution layer, run:
```bash
mvn clean package
```

### Running Tests
To run the automated isolated unit tests validation suite:

```bash
mvn test
```