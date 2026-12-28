package com.example.OrderServiceOpenFeign.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders4")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long restaurantId;
    private Long foodItemId;
    private String customerName;

    // constructors, getters and setters


    public Order() {
    }

    public Order(Long id, Long restaurantId,
                 Long foodItemId, String customerName) {

        this.id = id;
        this.restaurantId = restaurantId;
        this.foodItemId = foodItemId;
        this.customerName = customerName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public Long getFoodItemId() {
        return foodItemId;
    }

    public void setFoodItemId(Long foodItemId) {
        this.foodItemId = foodItemId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}