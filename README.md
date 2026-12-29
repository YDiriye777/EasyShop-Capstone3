# EasyShop — Capstone 3

EasyShop is an e-commerce API built with Java, Spring Boot and MySQL. It connects
to the existing course-provided website. This repository tracks the backend only.

## Features
- Browse products and filter by category, price or subcategory.
- Includes featured and non-featured products in searches.
- View categories; administrators can create, update and delete categories.
- Save all product fields, including stock, when an administrator updates a product.
- Log in and add, update or clear products in a persistent shopping cart.

Profile and checkout are optional future features and are not implemented.

## How to run locally
1. Extract the instructor's starter ZIP and retain the EasyShop web client.
2. Open this API project in IntelliJ as a Maven project (JDK 17 or 21).
3. In MySQL Workbench, open and run `database/create_database_easyshop.sql`.
   It recreates the EasyShop database; do not run it against data you want to keep.
4. Set `DB_USERNAME` and `DB_PASSWORD` in the IntelliJ run configuration
   if your local database uses credentials other than the starter defaults.
   Do not commit your actual credentials.
5. Run `ECommerceApplication.java`.
6. Open the separate `capstone-client-easyshop` folder in IntelliJ, open
   `index.html` and launch it using a browser icon.
7. Import the supplied Insomnia collection and run Setup, Categories,
   Bug Fixes and Shopping Cart. The API listens on localhost:8080.

Run automated Java tests using `mvnw.cmd test` on Windows
or `./mvnw test` on Linux/macOS.

## Interesting code
The product update method now copies stock, just as it copies price and other fields:

```java
existing.setStock(product.getStock());
return productRepository.save(existing);
```

The repository saves the updated product so the new stock remains in the database.

## Design
See [architecture and future features](docs/architecture.md).

## Screenshots
### Shopping cart
The logged-in user added headphones to the cart.

![Shopping cart with headphones](docs/screenshots/shopping-cart.webp)

### API testing
Insomnia returned all categories with HTTP 200 and all four checks passed.

![Insomnia categories request](docs/screenshots/categories-api.webp)

## Verification
- GitHub Actions: 7 automated Java tests passed.
- Local testing: setup, category management, product bug fixes and shopping cart requests completed in Insomnia (reported passing during the walkthrough).
- Website: login and adding an item to the shopping cart verified.

## Notes
This is a classroom demo. The supplied demo accounts and configuration are
not suitable for production. Use only local test data.

Year Up United | Java Capstone 3
