# PriceHawk 🦅

An automated price tracker for electronics, built with **Spring Boot** for the
Java Advanced Short-Burst Project (EhB, 2026-27).

## What it does

PriceHawk follows the prices of electronics in Belgian web shops so you don't have to.

- Keep a list of products to follow, each with a link to a web shop.
- Automatically visit the shops at fixed times and read the current price.
- Save every price in a database, so the full price history is kept.
- Detect when a price drops.
- Show which shop is the cheapest for a product.
- Everything is available through a REST API.

## Technologies

- **Spring Boot**: application framework
- **Spring Web**: REST API
- **Spring Data JPA + Hibernate**: storing products and price history
- **H2 Database**: development database
- **Spring Scheduling**: automatic price checks
- **Playwright for Java**: reading prices from web shop pages
- **Maven**: build and dependencies
