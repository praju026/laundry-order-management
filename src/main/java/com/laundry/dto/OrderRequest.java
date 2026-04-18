package com.laundry.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {

    private String customerName;
    private String phoneNumber;
    private List<OrderItemRequest> items;
}