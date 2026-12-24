# StockFlow – Smart Inventory & Order Management System

A backend REST API for businesses to manage products, categories, suppliers, warehouses, purchases, sales and inventory. Built as a 15-day learning + portfolio project.

## Tech stack
- Java 21, Maven
- Spring Boot **4.1.3** (note: the original plan said Spring Boot 3; the generated project uses 4)
- Spring Web MVC, Spring Data JPA, Bean Validation, Lombok, DevTools
- MySQL 8 — database `stockflow_db` on localhost:3306
- Base package: `com.stockflow.stockflow` with sub-packages `controller`, `service`, `repository`, `entity`, `dto`, `mapper`, `exception`, `config`
- GitHub: https://github.com/Ahmed220605/StockFlow (branch `main`)

## How Claude must work in this project (teaching mode)
The developer is learning Spring Boot and preparing for interviews. Claude acts as a mentor, not a code generator.
1. **Explain each concept before coding** (what it is, why it exists, how it fits the layers).
2. **Give requirements and let the developer write the code.** Do not hand out complete implementations up front. Small hints or snippets are fine when they are stuck.
3. **Review the developer's code** (read it straight from the files) before moving on: point out mistakes, explain *why* they are mistakes, and help debug.
4. **Don't edit the developer's Java code unless asked** — they write it themselves.
5. After each feature, **ask relevant interview questions** and check the answers.
6. Revise the Java OOP concepts behind what was just built.
7. Endpoints are tested by the developer in **Postman**; give them the request (method, URL, JSON body) and the expected status code.
8. Stick to the roadmap below: don't jump ahead to a later day's topic, but mention when an issue will be properly fixed on a later day.
9. At the end of each day, update the **Progress log** at the bottom of this file.

## 15-day roadmap
| Day | Topic | Build | Deliverable |
|---|---|---|---|
| 1 | Project setup & architecture | Generate project, configure MySQL, GitHub repo, application.properties, packages (controller, service, repository, entity, dto, exception, config), initial DB | Running app connected to MySQL |
| 2 | Category Management | Category entity, repository, service, controller; create / get all / get by id / update / delete | Complete Category CRUD API |
| 3 | Product Management | Product entity, repository, service, controller; Product → Category `@ManyToOne`; product CRUD | Product CRUD with category association |
| 4 | Validation & Exception Handling | Request DTOs (Product, Category), Response DTO, `@NotBlank` / `@NotNull` / `@Positive`, custom exceptions, global exception handler, standard API response structure | Validated APIs with consistent error responses |
| 5 | Supplier Management | Supplier entity + CRUD, contact info, supplier–product relationship where appropriate, search suppliers by name | Supplier management API |
| 6 | Warehouse Management | Warehouse entity + CRUD, warehouse-specific inventory records, product stock by warehouse, prevent duplicate product–warehouse records | Multiple warehouse support |
| 7 | Inventory Management | Inventory entity; add / reduce / adjust stock; check available quantity; prevent negative inventory; stock movement history | Working inventory system |
| 8 | Purchase Management | Purchase order + items, create PO, add products, calculate totals, confirm PO, increase inventory on receipt | Purchase workflow integrated with inventory |
| 9 | Sales & Order Management | Customer entity, sales order + items, create order, totals, stock availability check, reduce stock on confirmation | Sales order workflow |
| 10 | Transaction Management | `@Transactional`, rollback on failure, prevent partial purchase/sales updates, concurrent stock updates, optimistic locking with `@Version` | Reliable inventory & order transactions |
| 11 | User Authentication | User entity, registration, login API, BCrypt, Spring Security config, JWT generation & validation | Secure authentication |
| 12 | Role-Based Authorization | ADMIN & STAFF roles, role-based endpoint restrictions, secure product/inventory/order APIs, auth filter, 401/403 handling | Role-based access control |
| 13 | Advanced APIs & Reporting | Pagination, sorting, filtering, search by name & SKU, low-stock API, inventory valuation, sales & purchase summaries | Advanced APIs & reports |
| 14 | Testing & API Docs | JUnit 5, Mockito service tests, controller integration tests, auth tests, purchase/sales transaction tests, Swagger/OpenAPI | Tested & documented backend |
| 15 | Docker, Deployment & GitHub | Dockerfile, Docker Compose (app + MySQL), environment variables, production config, deploy, professional README, ER diagram, API docs & screenshots | Portfolio-ready backend |

## Known issues to fix later
- `spring.datasource.password` is hard-coded in `application.properties`. Move it to an environment variable (e.g. `${DB_PASSWORD}`); planned properly for Day 15, but should be done earlier.

- `GET /api/products` has an N+1 query problem (LAZY category read in `ProductMapper.toResponse`) → fix with `JOIN FETCH` on Day 13.
- Malformed JSON in a request body falls into the catch-all handler (500) → should be 400 (`HttpMessageNotReadableException`).
- Deleting a category that still has products fails on the foreign key (500) → should be 409.
- Deleting a supplier that is linked to a product should fail on the `product_supplier` foreign key (500, not tested yet) → should be 409. Same fix as for categories.
- Deleting a product or warehouse that has inventory records should fail on the foreign key the same way (500, not tested yet) → should be 409.

## Progress log
- **Day 1** — Done. Project generated, MySQL connected, pushed to GitHub.
- **Day 2** — Code complete (2026-12-14). Full Category CRUD: POST 201, GET all 200, GET by id 200, PUT 200, DELETE 204 (`ResponseEntity<Void>` + `status(NO_CONTENT).build()`). Compiles.
  - Concepts covered: HTTP methods ↔ CRUD, status codes, `ResponseEntity`, `@PathVariable` vs `@RequestBody`, `Void` wrapper, builder pattern, layer responsibility (don't change service return types to suit the controller).
  - Mistakes made & learned from: `ResponseEntity<>` diamond in a return type; passing a `void` call into `ok(...)`; changing the service to return `boolean` to work around it.
  - **Left open (pick up before Day 3):**
    - Full Postman run not yet confirmed, incl. what `GET /api/categories/{id}` returns after delete (expected 500 until Day 4's global handler).
    - Day 2 interview questions (10, on layers, DI, PUT vs PATCH, `@PathVariable`/`@RequestBody`, 204, JPA annotations, `Optional`, `RuntimeException`) not yet answered.
- **Day 3** — Code complete (2026-12-14), all 5 Product endpoints tested in Postman by the developer. `Product` entity (`name`, unique `sku`, `description`, `price` BigDecimal(10,2), `@ManyToOne(EAGER)` + `@JoinColumn(category_id, nullable=false)`), `ProductRepository`, `ProductService` (injects `CategoryService` and resolves the category by id on create/update), `ProductController` at `/api/products`.
  - Concepts covered: foreign keys and why the FK lives on the "many" side, `@ManyToOne` / `@JoinColumn`, `@Column` vs `@JoinColumn`, `@NotNull`/`@NotBlank` (Java) vs `nullable=false` (DB), BigDecimal for money, SKU, EAGER vs LAZY + N+1, service→service dependency (DRY), `findBy...` naming reserved for repositories.
  - Mistakes made & learned from: missing `@Entity`; `@NotBlank` on BigDecimal; `@UuidGenerator` on SKU; `@Column` on a relationship; `@DeleteMapping("/id")` without braces (compiles but breaks the route).
  - **Left open:** Day 3 interview questions not yet answered; optional `resolveCategory` helper in `ProductService`; unused `lombok.Setter` import in `ProductService`.
- **Day 4** — Code complete (2026-12-16). Request/response DTOs (Lombok classes; developer chose these over records), `CategoryMapper` / `ProductMapper` (`@Component`, never touch the DB), `Product.category` switched to LAZY, Bean Validation on request DTOs + `@Valid`, `DuplicateResourceException`, `GlobalExceptionHandler` (404, 400 + fieldErrors, 409, 405, 500), `ErrorResponse`, generic `ApiResponse<T>` for successes (DELETE stays 204 with no body).
  - Two-method design in services: `findXById` returns the entity (for services), `getXById` returns the DTO (for controllers).
  - Mistakes made & learned from: entity inside a DTO; `@Max` on a String (checks value, not length); `@NotBlank` on non-String fields (use `@NotNull`); wrong `ErrorResponse` import; inverted guard clause in `updateProduct`; `existsByName` on update (clashes with itself); `existBy...` typo that stops startup; body status different from the real HTTP status.
  - Teaching note: small pieces with one file or method at a time work much better than a full step at once.
  - Interview questions answered: `@NotBlank` vs `@NotNull`, `existsBySku` vs `existsBySkuAndIdNot`, 400 vs 404 vs 409.
  - **Left open:** the other Day 4 interview questions; optional `updateEntity` in both mappers.
- **Day 5** — Code complete (2026-12-23). `Supplier` entity (unique `email`; `name` not unique), full CRUD at `/api/suppliers`, search with `GET /api/suppliers/search?name=` (`findByNameContainingIgnoreCase`), many-to-many `Product.suppliers` through join table `product_supplier`, `POST /api/products/{productId}/suppliers/{supplierId}` and `GET /api/products/{productId}/suppliers`, handler for a missing request parameter (400).
  - Concepts covered: `@RequestParam` vs `@PathVariable`, derived query names, `@ManyToMany` + `@JoinTable`, `Set` vs `List`, objects passed by reference value, method overloading, why `ddl-auto=update` never removes old columns.
  - Mistakes made & learned from: `existsByEmailAndNotID` (field comes before the condition); update without `save()` that still returned 200; duplicate check on the old email; passing a `void` call into `save(...)`; `boolean` return type on a `findBy...` method; `stream` without `()`; relationship added to `Category` instead of `Product`.
  - Working note: Maven and IntelliJ share `target`, so don't run Maven while the app is running in IntelliJ. A false "cannot find symbol" is fixed with Build → Rebuild Project.
  - **Left open:** Day 5 interview questions; no endpoint yet to unlink a supplier from a product.
- **Day 6** — Code complete (2026-12-24). `Warehouse` entity (unique `name`) with full CRUD at `/api/warehouses`; `Inventory` entity (product + warehouse + quantity, unique pair `product_id, warehouse_id`), `POST /api/inventory` and `GET /api/inventory?productId=` (stock by warehouse).
  - Concepts covered: link entity vs `@ManyToMany` when the link has its own data, `@UniqueConstraint` over two columns, derived queries through a relationship (`findByProductId`), `@PositiveOrZero`.
  - Mistakes made & learned from: `@NotBlank` on numeric fields again (copied from an all-String DTO); `findBy...` returning one entity where many rows match; missing `@Valid` on PUT; missing `@Getter`/`@Setter` on a new entity.
  - Developer now writes the standard CRUD pattern alone from a short spec, so only new concepts need small steps and snippets.
  - **Left open:** `getStockByProduct` returns 200 with `[]` for an unknown product (should be 404); Day 6 interview questions.
- **Day 7** — Next: Inventory Management (add / reduce / adjust stock, prevent negative stock, movement history).
