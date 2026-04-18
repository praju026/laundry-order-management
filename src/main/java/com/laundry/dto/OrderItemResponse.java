package com.laundry.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItemResponse {

    private String garmentType;
    private int quantity;
    private double pricePerItem;
}