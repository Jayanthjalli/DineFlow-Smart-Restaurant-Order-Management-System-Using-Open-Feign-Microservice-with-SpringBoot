package com.example.OrderServiceOpenFeign.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OrderServiceOpenFeign.model.Order;

public interface OrderRepo
        extends JpaRepository<Order, Long> {

}