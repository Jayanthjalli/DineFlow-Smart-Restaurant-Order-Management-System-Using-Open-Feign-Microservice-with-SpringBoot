package com.example.OrderServiceOpenFeign.client;


import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.OrderServiceOpenFeign.response.FoodItem;
import com.example.OrderServiceOpenFeign.response.Restaurant;

@FeignClient(
	    name = "restaurantservice",
	    url = "http://localhost:9292"
	)
	public interface RestaurantClient {

	    @GetMapping("/restaurants/{id}")
	    Restaurant getRestaurant(@PathVariable("id") Long id);

	    @GetMapping("/restaurants/{id}/foods")
	    List<FoodItem> getFoods(@PathVariable("id") Long id);
	}