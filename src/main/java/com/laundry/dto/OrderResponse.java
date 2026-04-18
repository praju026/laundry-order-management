package com.laundry.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.laundry.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponse {

    private Long id;
    private String customerName;
    private String phoneNumber;
    private double totalAmount;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime createdAt;
    private OrderStatus status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime estimatedDelivery;
    private List<OrderItemResponse> items;
}