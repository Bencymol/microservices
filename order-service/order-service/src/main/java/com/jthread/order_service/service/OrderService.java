package com.jthread.order_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jthread.order_service.entity.Order;
import com.jthread.order_service.repository.OrderRepository;

@Service
public class OrderService {
	
    @Autowired
    private OrderRepository repo;

    public Order placeOrder(Order order) {
        return repo.save(order);
    }

    public List<Order> getOrders() {
        return repo.findAll();
    }
}
