# EasyShop API structure

```mermaid
flowchart LR
    Website[EasyShop website or Insomnia] --> Controller[REST controllers]
    Controller --> Service[Services]
    Service --> Repository[JPA repositories]
    Repository --> MySQL[(MySQL)]
```

Controllers receive requests. Services handle business logic. Repositories read
and write the database. Product, Category and CartItem are JPA entities.

## Work items
- Fix product search to include all matching products.
- Fix product updates to save stock.
- Implement category CRUD and admin-only changes.
- Implement a shopping cart for authenticated users.
- Verify using JUnit, Insomnia and the supplied website.
- Add real screenshots and prepare the demonstration.

## Future features (priority order)
1. Checkout: turn cart items into saved orders, adding order entities and service.
2. User profiles: allow customers to manage their own details.
3. Order history: add a protected endpoint listing a user's orders.
