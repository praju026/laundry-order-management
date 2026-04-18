package com.laundry.dto;

import com.laundry.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private long totalOrders;
    private double totalRevenue;
    private Map<OrderStatus, Long> statusBreakdown;
}