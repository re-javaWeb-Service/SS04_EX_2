package com.re.bt2.Entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    private String orderId;

    private String customerName;

    private String address;

    private String productId;

    private int quantity;
}