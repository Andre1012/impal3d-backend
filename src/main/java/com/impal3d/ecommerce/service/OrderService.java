
package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.model.Order;
import com.impal3d.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Optional<Order> findById(Integer id) {
        return repository.findById(id);
    }

    public List<Order> findByUserId(Integer userId) {
        return repository.findByUserId(userId);
    }

    public Order save(Order order) {
        return repository.save(order);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}
