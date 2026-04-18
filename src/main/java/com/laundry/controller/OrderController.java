package com.laundry.controller;

import com.laundry.dto.DashboardResponse;
import com.laundry.dto.OrderRequest;
import com.laundry.dto.OrderResponse;
import com.laundry.entity.Order;
import com.laundry.enums.OrderStatus;
import com.laundry.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderResponse createOrder(@RequestBody OrderRequest request) {
        return service.createOrder(request);
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam OrderStatus status) {
        return service.updateStatus(id, status);
    }

    @GetMapping
    public List<Order> getOrders(
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String name
    ) {
        return service.getOrders(status, phone, name);
    }
    @GetMapping("/dashboard")
    public DashboardResponse getDashboard() {
        return service.getDashboard();
    }
}