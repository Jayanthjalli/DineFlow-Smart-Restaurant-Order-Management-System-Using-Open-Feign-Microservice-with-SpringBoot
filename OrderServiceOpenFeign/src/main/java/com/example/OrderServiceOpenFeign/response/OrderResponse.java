package com.example.OrderServiceOpenFeign.response;


public class OrderResponse {

    private String customerName;

    private Restaurant restaurant;

    private FoodItem foodItem;

    public OrderResponse() {
    }

    public OrderResponse(String customerName,
                         Restaurant restaurant,
                         FoodItem foodItem) {

        this.customerName = customerName;
        this.restaurant = restaurant;
        this.foodItem = foodItem;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(FoodItem foodItem) {
        this.foodItem = foodItem;
    }
}