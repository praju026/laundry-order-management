package com.laundry.dto;

import lombok.Data;

@Data
public class OrderItemRequest {

    private String garmentType;
    private int quantity;
}