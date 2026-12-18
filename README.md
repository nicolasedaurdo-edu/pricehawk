# PriceHawk 

An automated price tracker for electronics, built with **Spring Boot** for the
Java Advanced Short-Burst Project (EhB, 2026-27).

## What it does

- Keep a list of products to follow, each with a link to a web shop and a CSS selector for the price.
- A headless browser (Playwright) opens the product page and reads the current price.
- A scheduled job checks all prices automatically every minute.
- Every price is stored in a database, so the full price history is kept.
- Statistics per product: lowest, highest, average and latest price, and whether the price dropped.
- Everything is available through a REST API.

## Technologies

| Technology | What I use it for |
|---|---|
| Spring Boot 4 | Application framework (auto-configuration, embedded Tomcat) |
| Spring Web MVC | REST API (`@RestController`, `@GetMapping`, `@PostMapping`) |
| Spring Data JPA + Hibernate | Entities, repositories, derived queries, `@ManyToOne` relation |
| H2 Database | In-memory database + H2 console |
| Spring Scheduling | Automatic price checks (`@Scheduled`) |
| Playwright for Java | Headless Chromium that reads prices from web pages |
| Java Streams | Price statistics (`mapToDouble`, `min`, `max`, `average`) |
| Maven | Build and dependencies |

## How to run

1. Install JDK 21 or newer.
2. Clone this repository and open it in IntelliJ (open the `pom.xml` as a project).
3. Run `PricehawkApplication`. The first price check downloads Chromium automatically (1–2 minutes).
4. Open http://localhost:8080/products in your browser.
5. Database: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:pricehawk`, user `sa`, no password).

## API endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/products` | All products |
| GET | `/products/{id}` | One product (404 if not found) |
| POST | `/products` | Create a product (JSON body) |
| GET | `/products/{id}/prices` | Price history of a product |
| POST | `/products/{id}/check` | Read the current price now with Playwright |
| GET | `/products/{id}/stats` | Lowest, highest, average, latest price and price drop |

## Challenges & what I learned

- **Maven import failed** in IntelliJ ("Unable to create injector"): a JDK / Maven importer mismatch.
- A leftover `Main.java` used an **implicitly declared class** (Java 25 feature) and broke compilation for Java 21.
- **Component scanning**: Spring only finds classes in the same package as `@SpringBootApplication` (or sub-packages). My controller was first in the test folder.
- **Path variables** need braces: `@GetMapping("/{id}")`, not `"/id"`.
- Every **`@Entity` needs a no-argument constructor**, otherwise Hibernate cannot read it from the database.
- **Dependency injection / Inversion of Control**: Spring creates the beans and injects them via the constructor.
- **Spring Data derived queries**: `findByProductIdOrderByCheckedAtAsc` generates SQL from the method name.
- **Playwright**: real web shops block bots, so I used books.toscrape.com (a site made for scraping) to test. Prices need parsing (currency symbols, European comma).
- http vs https on localhost, and the right JDBC URL in the H2 console.
