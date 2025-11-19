package com.tnsif.orderservice.controller;





import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.orderservice.entity.Orders;
import com.tnsif.orderservice.service.OrderService;

import java.util.List;

@RestController
@CrossOrigin // allow all origins for dev; tighten in prod
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping("/orderservice")
    public List<Orders> getAll() {
        return service.findAll();
    }

    @GetMapping("/orderservice/{id}")
    public ResponseEntity<Orders> getById(@PathVariable Integer id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/orderservice")
    public ResponseEntity<Orders> create(@RequestBody Orders order) {
        Orders saved = service.save(order);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/orderservice/{id}")
    public ResponseEntity<Orders> update(@PathVariable Integer id, @RequestBody Orders order) {
        Orders updated = service.update(id, order);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/orderservice/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
