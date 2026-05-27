package com.re.bt2.Controller;


import com.re.bt2.ApiResponse;
import com.re.bt2.Entity.Order;
import com.re.bt2.Unity.GenerateOrderId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    List<Order> orders = new ArrayList<>();

    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getOrder(){
        return ResponseEntity.ok(orders);
    }

    @PostMapping("/orders")
    public ResponseEntity<ApiResponse<Order>> postOrder(@RequestBody Order order){
       order.setOrderId(GenerateOrderId.generateId().toString());
       orders.add(order);
        // tạo response
        ApiResponse<Order> response = ApiResponse.<Order>builder()
                .code(201)
                .message("Create order success")
                .data(order)
                .build();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }
}
