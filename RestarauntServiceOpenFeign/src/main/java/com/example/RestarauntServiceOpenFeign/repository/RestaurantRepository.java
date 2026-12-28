package com.example.RestarauntServiceOpenFeign.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RestarauntServiceOpenFeign.model.Restaurant;

public interface RestaurantRepository
        extends JpaRepository<Restaurant, Long> {

}