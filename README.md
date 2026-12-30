# 🍽️ DineFlow – Smart Restaurant & Order Management System

## 📌 Project Overview

DineFlow is a microservices-based Restaurant and Order Management System developed using **Java, Spring Boot, Spring Data JPA, and Spring Cloud OpenFeign**.

The application consists of two independent microservices: Restaurant Service and Order Service.

The Restaurant Service manages restaurant information and food items, while the Order Service manages customer orders.

The Order Service communicates with the Restaurant Service using **Spring Cloud OpenFeign** to retrieve restaurant and food item information. It then combines the data and returns a consolidated order response.

This project demonstrates microservices architecture, declarative REST communication, database integration, and RESTful API development.

## 🚀 Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Cloud 2026.0.1
- Spring Cloud OpenFeign
- Spring Data JPA
- Hibernate ORM
- MySQL Database
- Spring Web MVC
- Maven
- Springdoc OpenAPI
- RESTful APIs

## 🏗️ Microservices Architecture

The project consists of two independent Spring Boot applications.

### 1. Restaurant Service

**Port:** `9292`

The Restaurant Service manages restaurant information and associated food items.

**Responsibilities:**
- Retrieve all restaurants.
- Retrieve restaurant details by ID.
- Create new restaurants.
- Add food items to restaurants.
- Retrieve all food items belonging to a restaurant.
- Store restaurant and food item information in MySQL.

### 2. Order Service

**Port:** `9191`

The Order Service manages customer orders and communicates with the Restaurant Service using OpenFeign.

**Responsibilities:**
- Create customer orders.
- Retrieve order information by order ID.
- Fetch restaurant information from the Restaurant Service.
- Retrieve food items associated with a restaurant.
- Identify the selected food item using its ID.
- Combine customer, restaurant, and food item information into a single response.

## 🔄 Microservices Communication Using OpenFeign

This project implements service-to-service communication using **Spring Cloud OpenFeign**.

OpenFeign is a declarative REST client that simplifies communication between microservices.

Instead of manually writing HTTP requests, the application defines an interface using `@FeignClient` and maps remote API endpoints using annotations.

### Communication Flow

1. The client sends an order creation request to the Order Service.
2. The Order Service stores the order details in MySQL.
3. The client requests order details using the order ID.
4. The Order Service retrieves the order from its repository.
5. OpenFeign calls the Restaurant Service to retrieve restaurant details.
6. OpenFeign retrieves the restaurant's food items.
7. The Order Service identifies the selected food item using the food item ID stored in the order.
8. The application combines all information into an `OrderResponse` object.
9. The consolidated response is returned to the client.

### Architecture Diagram

                  CLIENT / POSTMAN
                         |
                         |
                         v
             +-----------------------+
             |     ORDER SERVICE     |
             |                       |
             |      Port: 9191       |
             +-----------------------+
                         |
                  OrderController
                         |
                     OrderRepo
                         |
                         v
                    MySQL DB
                         |
                         |
                  RestaurantClient
                    @FeignClient
                         |
                         |
                  OpenFeign Request
                         |
                         v
             +-----------------------+
             |   RESTAURANT SERVICE  |
             |                       |
             |      Port: 9292       |
             +-----------------------+
                         |
                  RestaurantController
                         |
               +---------+---------+
               |                   |
        RestaurantRepo       FoodItemRepository
               |                   |
               +---------+---------+
                         |
                         v
                     MySQL DB
                         |
                         v
              Restaurant & FoodItem
                      Response
                         |
                         v
                   Order Service
                         |
                  OrderResponse DTO
                         |
                         v
                   CLIENT / POSTMAN


## 📂 Project Structure

DineFlow/
│
├── OrderServiceOpenFeign/
│   │
│   ├── src/main/java/
│   │   └── com/example/OrderServiceOpenFeign/
│   │       │
│   │       ├── client/
│   │       │   └── RestaurantClient.java
│   │       │
│   │       ├── controller/
│   │       │   └── OrderController.java
│   │       │
│   │       ├── model/
│   │       │   └── Order.java
│   │       │
│   │       ├── repository/
│   │       │   └── OrderRepo.java
│   │       │
│   │       ├── response/
│   │       │   ├── FoodItem.java
│   │       │   ├── Restaurant.java
│   │       │   └── OrderResponse.java
│   │       │
│   │       └── OrderServiceOpenFeignApplication.java
│   │
│   ├── src/main/resources/
│   │   └── application.properties
│   │
│   └── pom.xml
│
├── RestarauntServiceOpenFeign/
│   │
│   ├── src/main/java/
│   │   └── com/example/RestarauntServiceOpenFeign/
│   │       │
│   │       ├── controller/
│   │       │   └── RestaurantController.java
│   │       │
│   │       ├── model/
│   │       │   ├── Restaurant.java
│   │       │   └── FoodItem.java
│   │       │
│   │       ├── repository/
│   │       │   ├── RestaurantRepository.java
│   │       │   └── FoodItemRepository.java
│   │       │
│   │       └── RestarauntServiceOpenFeignApplication.java
│   │
│   ├── src/main/resources/
│   │   └── application.properties
│   │
│   └── pom.xml
│
└── README.md


## 🗄️ Database Design

The project uses MySQL as its database.

**Database Name:** `microserviceex`

### 1. Restaurant Entity

| Field | Data Type |
|---|---|
| id | Long |
| name | String |

Table Name: `Restaurant4`

### 2. FoodItem Entity

| Field | Data Type |
|---|---|
| id | Long |
| name | String |
| price | Double |
| restaurant | Restaurant |

Table Name: `fooditems4`

The project implements a Many-to-One relationship between FoodItem and Restaurant using `@ManyToOne`.

Multiple food items can belong to one restaurant.

### 3. Order Entity

| Field | Data Type |
|---|---|
| id | Long |
| restaurantId | Long |
| foodItemId | Long |
| customerName | String |

Table Name: `orders4`

The Order entity stores restaurant and food item IDs rather than maintaining direct JPA relationships with the Restaurant Service entities.

## 🔗 REST API Endpoints

### Restaurant Service APIs

Base URL: `http://localhost:9292`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/restaurants` | Retrieve all restaurants |
| GET | `/restaurants/{id}` | Retrieve restaurant by ID |
| POST | `/restaurants/add` | Add a new restaurant |
| GET | `/restaurants/{id}/foods` | Retrieve food items by restaurant ID |
| POST | `/restaurants/additems` | Add a food item |

### Order Service APIs

Base URL: `http://localhost:9191`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Place a new order |
| GET | `/orders/{id}` | Retrieve order details with restaurant and food item information |

## 📝 Sample API Requests and Responses

### 1. Add Restaurant

**POST** `/restaurants/add`

Request Body:

```json
{
  "name": "Food Palace"
}
```

### 2. Add Food Item

**POST** `/restaurants/additems`

Request Body:

```json
{
  "name": "Chicken Biryani",
  "price": 250.0,
  "restaurant": {
    "id": 1
  }
}
```

### 3. Retrieve All Restaurants

**GET** `/restaurants`

Example:

```http
http://localhost:9292/restaurants
```

### 4. Retrieve Food Items by Restaurant ID

**GET** `/restaurants/1/foods`

Example:

```http
http://localhost:9292/restaurants/1/foods
```

### 5. Place an Order

**POST** `/orders`

Request Body:

```json
{
  "restaurantId": 1,
  "foodItemId": 1,
  "customerName": "Rahul"
}
```

The application saves the order information in the Order Service database.

### 6. Retrieve Complete Order Details

**GET** `/orders/1`

Example:

```http
http://localhost:9191/orders/1
```

Sample Response:

```json
{
  "customerName": "Rahul",
  "restaurant": {
    "id": 1,
    "name": "Food Palace"
  },
  "foodItem": {
    "id": 1,
    "name": "Chicken Biryani",
    "price": 250.0,
    "restaurant": {
      "id": 1,
      "name": "Food Palace"
    }
  }
}
```

The response combines customer order information, restaurant details, and selected food item information.

## ⚙️ Database Configuration

Create the MySQL database:

```sql
CREATE DATABASE microserviceex;
```

### Restaurant Service Configuration

File: `RestarauntServiceOpenFeign/src/main/resources/application.properties`

spring.application.name=RestarauntServiceOpenFeign

server.port=9292

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/microserviceex
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update

spring.cloud.config.enabled=false
spring.cloud.config.import-check.enabled=false


### Order Service Configuration

File: `OrderServiceOpenFeign/src/main/resources/application.properties`

spring.application.name=OrderServiceOpenFeign

server.port=9191

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/microserviceex
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update

spring.cloud.config.enabled=false
spring.main.lazy-initialization=true
```

Update the MySQL username and password according to your local configuration.

## ⚙️ OpenFeign Configuration

The RestaurantClient interface is responsible for communication between Order Service and Restaurant Service.

```java
@FeignClient(
    name = "restaurantservice",
    url = "http://localhost:9292"
)
public interface RestaurantClient {

    @GetMapping("/restaurants/{id}")
    Restaurant getRestaurant(
        @PathVariable("id") Long id
    );

    @GetMapping("/restaurants/{id}/foods")
    List<FoodItem> getFoods(
        @PathVariable("id") Long id
    );
}

The `@EnableFeignClients` annotation enables Feign client support in the Order Service application.

@SpringBootApplication
@EnableFeignClients
public class OrderServiceOpenFeignApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(
            OrderServiceOpenFeignApplication.class,
            args
        );
    }
}


## ▶️ How to Run the Project

### Prerequisites

- Java JDK 25
- MySQL Server
- Maven
- IntelliJ IDEA / Eclipse / Spring Tool Suite
- Postman

### Step 1: Clone the Repository

```bash
git clone <your-github-repository-url>
```

### Step 2: Import Both Microservices

Import the following projects separately into your IDE as Maven projects:

1. `RestarauntServiceOpenFeign`
2. `OrderServiceOpenFeign`

### Step 3: Configure MySQL

Create the `microserviceex` database and configure the database credentials in both application.properties files.

### Step 4: Start Restaurant Service

Navigate to the Restaurant Service directory:

```bash
cd RestarauntServiceOpenFeign
```

Run:

```bash
mvn spring-boot:run
```

Restaurant Service starts at:

```text
http://localhost:9292
```

### Step 5: Start Order Service

Navigate to the Order Service directory:

```bash
cd OrderServiceOpenFeign
```

Run:

```bash
mvn spring-boot:run
```

Order Service starts at:

```text
http://localhost:9191
```

### Step 6: Test APIs Using Postman

First, create a restaurant and add food items.

Next, place an order using the Order Service.

Finally, retrieve complete order details using:

```http
GET http://localhost:9191/orders/1
```

Make sure both microservices are running before retrieving complete order details.

## 📖 Swagger API Documentation

The Restaurant Service includes Springdoc OpenAPI dependency.

After starting the Restaurant Service, access:

```text
http://localhost:9292/swagger-ui/index.html
```

## ✨ Key Features

- Microservices-based architecture.
- Separate Restaurant and Order services.
- Inter-service communication using Spring Cloud OpenFeign.
- Declarative REST client implementation.
- Restaurant management.
- Food item management.
- Customer order management.
- MySQL database integration.
- Spring Data JPA integration.
- Entity relationship mapping.
- DTO-based consolidated response.
- Retrieval of restaurant and food item information through remote service calls.
- Separate application ports and configurations.

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing microservices using Spring Boot.
- Understanding microservices architecture.
- Implementing service-to-service communication.
- Using Spring Cloud OpenFeign.
- Creating declarative REST clients.
- Working with Spring Data JPA and Hibernate.
- Integrating MySQL databases.
- Implementing RESTful APIs.
- Handling data transfer between microservices.
- Combining responses from multiple services.
- Working with entity relationships and repositories.
- Testing microservices using Postman.

## 🔮 Future Enhancements

- Implement API Gateway using Spring Cloud Gateway.
- Integrate Eureka Service Discovery.
- Implement centralized exception handling.
- Add Resilience4j for fault tolerance.
- Implement Spring Security and JWT authentication.
- Add order status and payment management.
- Introduce Docker containerization.
- Implement centralized configuration management.

## 👨‍💻 Conclusion

DineFlow demonstrates a Restaurant and Order Management System using Java, Spring Boot, Spring Data JPA, and Spring Cloud OpenFeign.

The project showcases how independent microservices communicate with each other to retrieve and combine information through REST APIs.

It provides practical knowledge of microservices architecture, declarative REST communication, database integration, and distributed application development.

**DineFlow – Simplifying Restaurant and Order Management Through Microservices.**
