# 01 - Business Overview

## Purpose
NVNO is a multi-seller online marketplace (similar to Flipkart or Amazon India).
Sellers list products, customers buy them, and the platform handles payment, stock,
invoicing, delivery and reporting.

## Users (Actors)
| Actor | Responsibilities |
|---|---|
| Customer | Register, log in, browse products, manage cart and wishlist, place orders, pay, track delivery |
| Seller | Manage own products and stock, view own orders |
| Admin | Manage users, categories, products and platform settings |
| Delivery personnel | Receive assigned shipments, update delivery status |
| Finance team | View payments, invoices, refunds and revenue reports |

## Core Business Flow
```
Browse -> Cart -> Place Order -> Reserve Stock -> Pay -> Confirm Order
       -> Generate Invoice -> Notify Customer -> Ship -> Deliver
```

## Business Modules
1. User Management
2. Authentication and Authorization
3. Address Management
4. Product Management
5. Category Management
6. Inventory Management
7. Shopping Cart
8. Wishlist
9. Order Management
10. Payment Management
11. Invoice Management
12. Notification Management
13. Delivery Management
14. Admin Management
15. Reports and Analytics
16. AI Shopping Assistant

## Scope Decisions
- Each order line belongs to one seller. Seller payouts and split settlement are out of scope initially.
- Payments start as a mock; the Razorpay sandbox is added later.
- No frontend. APIs are tested with Postman and designed so a web or mobile app can use them later.

## Assumptions
- Currency is INR.
- Customers pay online only (no cash on delivery) in the first version.
- One shipping address per order.

## Out of Scope (for now)
Returns workflow, coupons and discounts, seller payouts, multi-currency, multi-language.
