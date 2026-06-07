package com.example.digitalstore.controller;

import com.example.digitalstore.entity.Order;
import com.example.digitalstore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order createOrder(@RequestParam Long userId, @RequestParam Long cartId) {
        return orderService.createOrder(userId, cartId);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {
        return orderService.getUserOrders(userId);
    }

    @GetMapping
    public List<Order> getAll() {
        return orderService.getAll();
    }
}
