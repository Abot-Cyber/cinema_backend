# Cinema Ticketing & Concession Kiosk: Backend

Spring Boot REST API for the cinema kiosk. It stores the menu and orders in MySQL and calculates every bill on the server, so prices are never trusted from the browser.

## Tech
- Java 21, Spring Boot, Spring Web, Spring Data JPA, Validation
- MySQL 8
- Maven

## Rules enforced by the server
- Under 15 = kid (kid tickets only), 15 and over = adult (adult tickets only)
- Alcohol is 18+
- At least one ticket per order
- Couple discount: 10% off the subtotal
- Bulk discount: $5 off when the bill (after the couple discount) is over $30

## Setup
1. Create the database and tables by running database/schema.sql in MySQL Workbench.
2. Set your database password as an environment variable (never commit it):
   
    - Optional: DB_URL, DB_USERNAME (defaults: jdbc:mysql://localhost:3306/cinema, root)
    - In IntelliJ: Run > Edit Configurations > Main > Environment variables.
3. Run Main. The server starts on http://localhost:8080 and DataSeeder inserts the menu.

## Endpoints
| Method | URL | Purpose |
|---|---|---|
| GET | /api/menu | List the menu |
| POST | /api/eligibility | Check kid/adult and alcohol eligibility |
| POST | /api/orders/quote | Calculate a bill without saving |
| POST | /api/orders | Validate and save an order (201) |
| GET | /api/orders/{id} | Read a saved order |

Example body for /api/orders/quote and /api/orders:

{
"customerName": "Gabi",
"age": 23,
"attendanceType": "COUPLE",
"items": [
{ "itemCode": "t-adult-vip", "quantity": 1 },
{ "itemCode": "s-nachos", "quantity": 1 }
]
}
## Frontend
The vanilla JavaScript frontend lives in a separate repository: 