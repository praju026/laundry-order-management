package com.laundry.service;

import com.laundry.dto.*;
import com.laundry.entity.*;
import com.laundry.enums.OrderStatus;
import com.laundry.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    private final Map<String, Double> priceMap = Map.of(
            "Shirt", 50.0,
            "Pants", 70.0,
            "Saree", 100.0
    );

    public OrderResponse createOrder(OrderRequest request) {

        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setPhoneNumber(request.getPhoneNumber());
        order.setEstimatedDelivery(LocalDateTime.now().plusDays(2));

        List<OrderItem> items = new ArrayList<>();
        double total = 0;

        for (OrderItemRequest reqItem : request.getItems()) {

            double price = priceMap.getOrDefault(reqItem.getGarmentType(), 50.0);

            OrderItem item = new OrderItem();
            item.setGarmentType(reqItem.getGarmentType());
            item.setQuantity(reqItem.getQuantity());
            item.setPricePerItem(price);
            item.setOrder(order);

            total += price * reqItem.getQuantity();
            items.add(item);
        }

        order.setItems(items);
        order.setTotalAmount(total);
        order.setStatus(OrderStatus.RECEIVED);
        order.setCreatedAt(LocalDateTime.now());

        Order saved = orderRepository.save(order);

        return mapToResponse(saved);
    }

    private OrderResponse mapToResponse(Order order) {

        List<OrderItemResponse> items = order.getItems().stream()
                .map(i -> new OrderItemResponse(
                        i.getGarmentType(),
                        i.getQuantity(),
                        i.getPricePerItem()
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getPhoneNumber(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getStatus(),
                order.getEstimatedDelivery(),
                items
        );
    }

    public Order updateStatus(Long id, OrderStatus status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);

        if (status == OrderStatus.PROCESSING) {
            order.setEstimatedDelivery(LocalDateTime.now().plusDays(1));
        } else if (status == OrderStatus.READY || status == OrderStatus.DELIVERED) {
            order.setEstimatedDelivery(LocalDateTime.now());
        }

        return orderRepository.save(order);
    }

    public List<Order> getOrders(OrderStatus status, String phone, String name) {

        if (status != null) return orderRepository.findByStatus(status);
        if (phone != null) return orderRepository.findByPhoneNumber(phone);
        if (name != null) return orderRepository.findByCustomerNameContainingIgnoreCase(name);

        return orderRepository.findAll();
    }
    public DashboardResponse getDashboard() {

        List<Order> orders = orderRepository.findAll();

        long totalOrders = orders.size();

        double totalRevenue = orders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();

        Map<OrderStatus, Long> statusCount = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getStatus,
                        Collectors.counting()
                ));

        return new DashboardResponse(totalOrders, totalRevenue, statusCount);
    }


}