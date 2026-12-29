package org.example.controllers;

import org.example.daos.OrderDao;
import org.example.daos.ProductDao;
import org.example.models.Order;
import org.example.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderDao orderDao;

    @GetMapping
    public List<Order> getAll() {
        return orderDao.getAll();
    }

    @GetMapping(path = "/{id}")
    public Order get(@PathVariable int id) {
        Order order = orderDao.getById(id);
        if(order == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        return order;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Order create(@RequestBody Order order) {
        return orderDao.create(order);
    }

    @PutMapping(path = "/{id}")
    public Order update(@RequestBody Order order, @PathVariable int id) {
        Order oldOrder = orderDao.getById(id);
        if(oldOrder == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        order.setId(id);
        return orderDao.update(order);
    }

    @DeleteMapping(path = "/{id}")
    public int delete(@PathVariable int id) {
        int affectedRows = orderDao.delete(id);
        if(affectedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        return affectedRows;
    }
}
