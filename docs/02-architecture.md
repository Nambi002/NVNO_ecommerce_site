# 02 - Architecture

## Style
Microservices, one database per service, REST for synchronous calls and
Apache Kafka for asynchronous events (added in Stage B).

## High-Level Diagram
```
                     Clients (Postman / Web / Mobile)
                                  |
                          +-------v--------+
                          |  API Gateway   |
                          +-------+--------+
   +--------+---------+-----------+-----------+----------+----------+
   v        v         v           v           v          v          v
 user-   product-  inventory-   cart-      order-    payment-   delivery-
 service service   service      service    service   service    service
   |        |         |           |           |          |          |
 userdb  productdb inventorydb  cartdb      orderdb   paymentdb  deliverydb
                                  |
                    +-------------v--------------+
                    |   Apache Kafka (events)    |
                    +------+-------------+-------+
                           v             v
                  notification-     invoice-service --> Zoho Books
                  service           reporting-service
                  ai-assistant-service --> LLM (Spring AI)

Shared infrastructure: Redis, Docker, Kubernetes, AWS
```

## Services
| Service | Port | Owns | Notes |
|---|---|---|---|
| api-gateway | 8080 | Routing, edge security | Added in Stage B |
| user-service | 8081 | Users, roles, addresses, JWT login | Authentication lives here |
| product-service | 8082 | Products, categories | Read-heavy, cache candidate |
| inventory-service | 8083 | Stock, reservations | Strong consistency needed |
| cart-service | 8084 | Cart, wishlist | Temporary shopping state |
| order-service | 8085 | Orders, items, status history | Workflow owner |
| payment-service | 8086 | Payments, refunds | Razorpay integration |
| invoice-service | 8087 | Invoices | Zoho Books sync |
| notification-service | 8088 | Email/SMS | Event-driven |
| delivery-service | 8089 | Shipments, agents | Tracking |
| reporting-service | 8090 | Analytics | Built from events |
| ai-assistant-service | 8091 | AI chat, recommendations | Spring AI |

Admin features live inside the owning service (for example `/api/v1/admin/products`),
protected by the ADMIN role. There is no separate admin service.

## Design Rules
1. Each service owns its database. No service reads another service's tables.
2. No cross-service foreign keys. Services store other services' IDs as plain values.
3. Orders store a snapshot of price and address at the time of purchase.
4. Schema changes only through Flyway migrations.
5. Money uses NUMERIC(12,2), never float or double.
6. API paths are versioned: `/api/v1/...`.

## Package Convention (per service)
```
com.nvno.<service>
  controller/   REST endpoints
  service/      business logic
  repository/   database access
  entity/       JPA entities
  dto/          request and response objects
  exception/    custom exceptions and global handler
  config/       configuration classes
```

## Technology Introduction Plan
| Technology | Stage |
|---|---|
| Spring Boot, PostgreSQL, Flyway, Security/JWT | A |
| API Gateway, Kafka, Saga | B |
| Redis | C |
| Testcontainers, quality | D |
| Docker, Compose | E |
| GitHub Actions, AWS | F |
| Kubernetes | G |
| Spring AI | H |

## Decision Log
| # | Decision | Reason |
|---|---|---|
| 1 | Monorepo | Simpler for a single developer |
| 2 | Auth merged into user-service | A separate auth service is unnecessary at this size |
| 3 | Cart and wishlist in one service | Both are user shopping state |
| 4 | Inventory built before Order | Order needs stock check and reservation |
