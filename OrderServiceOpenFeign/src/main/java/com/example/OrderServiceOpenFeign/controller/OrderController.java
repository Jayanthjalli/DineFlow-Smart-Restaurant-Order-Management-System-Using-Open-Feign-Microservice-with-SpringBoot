package com.example.OrderServiceOpenFeign.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OrderServiceOpenFeign.client.RestaurantClient;
import com.example.OrderServiceOpenFeign.model.Order;
import com.example.OrderServiceOpenFeign.repository.OrderRepo;
import com.example.OrderServiceOpenFeign.response.FoodItem;
import com.example.OrderServiceOpenFeign.response.OrderResponse;
import com.example.OrderServiceOpenFeign.response.Restaurant;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private RestaurantClient restaurantClient;

    // Place Order
    @PostMapping
    public Order placeOrder(@RequestBody Order order) {

        return orderRepo.save(order);
    }

    // Get Order Details
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderDetails(
            @PathVariable("id") Long id) {

        // Get order from database
        Order order = orderRepo.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Order not found: " + id));

        // Get restaurant details using Feign
        Restaurant restaurant =
                restaurantClient.getRestaurant(
                        order.getRestaurantId());

        // Get food items using Feign
        List<FoodItem> foodItems =
                restaurantClient.getFoods(
                        order.getRestaurantId());

        // Find selected food item
        FoodItem selected = foodItems.stream()
                .filter(food ->
                    food.getId() != null &&
                    food.getId().equals(order.getFoodItemId()))
                .findFirst()
                .orElseThrow(() ->
                    new RuntimeException(
                        "Food item ID " + order.getFoodItemId()
                        + " not found for Restaurant ID "
                        + order.getRestaurantId()
                    ));

        // Return combined response
        OrderResponse response = new OrderResponse(
                order.getCustomerName(),
                restaurant,
                selected
        );

        return ResponseEntity.ok(response);
    }
}