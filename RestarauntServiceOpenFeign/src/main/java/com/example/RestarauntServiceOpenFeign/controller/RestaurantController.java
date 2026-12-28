package com.example.RestarauntServiceOpenFeign.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.RestarauntServiceOpenFeign.model.FoodItem;
import com.example.RestarauntServiceOpenFeign.model.Restaurant;
import com.example.RestarauntServiceOpenFeign.repository.FoodItemRepository;
import com.example.RestarauntServiceOpenFeign.repository.RestaurantRepository;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    private final RestaurantRepository restaurantRepository;

    private final FoodItemRepository foodItemRepository;

    public RestaurantController(
            RestaurantRepository restaurantRepository,
            FoodItemRepository foodItemRepository) {

        this.restaurantRepository = restaurantRepository;
        this.foodItemRepository = foodItemRepository;
    }

    // Get all restaurants
    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    // Get restaurant by ID
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(
            @PathVariable Long id) {

        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Restaurant not found: " + id));

        return ResponseEntity.ok(restaurant);
    }

    // Add restaurant
    @PostMapping("/add")
    public ResponseEntity<Restaurant> addRestaurant(
            @RequestBody Restaurant restaurant) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(restaurantRepository.save(restaurant));
    }

    // Get all food items of a restaurant
    @GetMapping("/{id}/foods")
    public List<FoodItem> getAllItems(
            @PathVariable Long id) {

        return foodItemRepository.findByRestaurantId(id);
    }

    // Add food item
    @PostMapping("/additems")
    public ResponseEntity<FoodItem> createFoodItem(
            @RequestBody FoodItem foodItem) {

        Restaurant restaurant = restaurantRepository
                .findById(foodItem.getRestaurant().getId())
                .orElseThrow(() ->
                    new RuntimeException("Restaurant not found"));

        foodItem.setRestaurant(restaurant);

        FoodItem savedFoodItem = foodItemRepository.save(foodItem);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedFoodItem);
    }
}