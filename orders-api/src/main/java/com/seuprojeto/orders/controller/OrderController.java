/*package com.seuprojeto.orders.controller;

import com.seuprojeto.orders.entity.Order;
import com.seuprojeto.orders.service.OrderService;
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
    public Order create(@RequestBody Order order) {
        return service.create(order);
    }

    @GetMapping
    public List<Order> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return service.findById(id);
    }
}
*/

package com.seuprojeto.orders.controller;

import com.seuprojeto.orders.dto.CreateOrderRequest;
import com.seuprojeto.orders.dto.UpdateOrderStatusRequest;
import com.seuprojeto.orders.entity.Order;
import com.seuprojeto.orders.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Order> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody @Valid CreateOrderRequest request) {
        Order order = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }
@PatchMapping("/{id}/status")
public ResponseEntity<Order> updateStatus(
        @PathVariable Long id,
        @RequestBody @Valid UpdateOrderStatusRequest request
) {
    Order updated = service.updateStatus(id, request.getStatus());
    return ResponseEntity.ok(updated);
}



}

