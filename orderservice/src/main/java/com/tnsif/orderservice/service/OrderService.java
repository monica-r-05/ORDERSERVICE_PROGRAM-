package com.tnsif.orderservice.service;




import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tnsif.orderservice.entity.Orders;
import com.tnsif.orderservice.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Orders> findAll() {
        return repository.findAll();
    }

    public Optional<Orders> findById(Integer id) {
        return repository.findById(id);
    }

    public Orders save(Orders order) {
        return repository.save(order);
    }

    public Orders update(Integer id, Orders updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setCustomerName(updated.getCustomerName());
                    existing.setProduct(updated.getProduct());
                    existing.setQuantity(updated.getQuantity());
                    existing.setUnitPrice(updated.getUnitPrice());
                    existing.setOrderDate(updated.getOrderDate());
                    existing.setStatus(updated.getStatus());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new IllegalArgumentException("Order not found with id " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
