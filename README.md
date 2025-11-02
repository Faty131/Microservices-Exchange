<h1 align="center" > E-Commerce Microservices</h1>

<p align="center">
  <strong>Two Spring Boot microservices for an e-commerce system with automatic currency conversion using ExchangeRate-API</strong>
</p>


<p align="center">
  <strong>Developed by: Boutaina Er-ragragy</strong>
</p>

---

##  Project Description

This project implements two Spring Boot microservices that manage products and purchases with real-time currency conversion across 161 currencies using ExchangeRate-API.

##  Project Structure

Microservices-ECommerce

├── msProductB/ # Product Management Microservice

├── msAchatB/ # Purchase Management Microservice

├── screenshots/ # All test documentation

└── README.md # Project documentation


---

##  Database Management

<p align="center">
  <img src="screenshots/database/Product Database.png" alt="Product Database" width="600"><br>
  <em>Figure 1: Product Database in phpMyAdmin</em>
</p>

<p align="center">
  <img src="screenshots/database/Purchase Database.png" alt="Purchase Database" width="600"><br>
  <em>Figure 2: Purchase Database Structure</em>
</p>

<p align="center">
  <img src="screenshots/database/Purchase Product Database.png" alt="Purchase Database" width="600"><br>
  <em>Figure 3: Purchase Product Database Structure</em>
</p>

---

##  Product Microservice (msProductB)

### API Endpoints
- `GET /api/product/{id}` - Get product by ID
- `POST /api/product/add` - Create new product
- `PUT /api/product/update/{id}` - Update product
- `DELETE /api/product/delete/{id}` - Delete product
- `GET /api/product/all` - Get all products 
### Test Results

<p align="center">
  <img src="screenshots/product/post1.png" alt="Create Product" width="600"><br>
  <em>Figure 4: Create Product (POST)</em>
</p>

<p align="center">
  <img src="screenshots/product/post.png" alt="Create Product" width="600"><br>
  <em>Figure 5: Create Product D (POST)</em>
</p>
<p align="center">
  <img src="screenshots/product/get1.png" alt="Get Product" width="600"><br>
  <em>Figure 6: Get Product by ID (GET)</em>
</p>


<p align="center">
  <img src="screenshots/product/put.png" alt="Update Product" width="600"><br>
  <em>Figure 7: Update Product  (PUT)</em>
</p>

<p align="center">
  <img src="screenshots/product/delete.png" alt="Delete Product" width="600"><br>
  <em>Figure 8: Delete Product (DELETE)</em>
</p>

<p align="center">
  <img src="screenshots/product/get.png" alt="Get Product" width="600"><br>
  <em>Figure 9: Get Product by ID 4 (GET)</em>
</p>

<p align="center">
  <img src="screenshots/product/getAll.png" alt="Get Product" width="600"><br>
  <em>Figure 10: Get All Products (GET)</em>
</p>

---

##  Purchase Microservice (msAchatB)

### API Endpoints
- `POST /api/achat` - Create purchase with currency conversion
- `GET /api/achat/{id}` - Get purchase details
- `PUT /api/achat/{id}` - Update purchase
- `DELETE /api/achat/{id}` - Delete purchase
- `GET /api/achat/all` - Get all purchase

### Test Results

<p align="center">
  <img src="screenshots/purchase/post.png" alt="Create Purchase USD" width="600"><br>
  <em>Figure 11: Create Purchase with USD Conversion</em>
</p>

<p align="center">
  <img src="screenshots/purchase/get.png" alt="Delete Purchase" width="600"><br>
  <em>Figure 12: Get Purchase</em>
</p>

<p align="center">
  <img src="screenshots/purchase/put.png" alt="Update Purchase AED" width="600"><br>
  <em>Figure 13: Update Purchase with AED Conversion</em>
</p>

<p align="center">
  <img src="screenshots/purchase/delete.png" alt="Delete Purchase" width="600"><br>
  <em>Figure 14: Delete Purchase</em>
</p>

<p align="center">
  <img src="screenshots/purchase/getall.png" alt="Delete Purchase" width="600"><br>
  <em>Figure 15: Get all purchase</em>
</p>

---

##  Quick Start

### Prerequisites
- Java 17
- Maven 3.6+
- XAMPP (MySQL)
- ExchangeRate-API key

