package org.example.controllers;

import org.example.daos.OrderItemDao;
import org.example.models.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/order-items")
public class OrderItemController {
    @Autowired
    private OrderItemDao orderItemDao;

    @GetMapping
    public List<OrderItem> getAll() {
        return orderItemDao.getAll();
    }

    @GetMapping(path = "/{id}")
    public OrderItem get(@PathVariable int id) {
        OrderItem orderItem = orderItemDao.getById(id);
        if(orderItem == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order item not found");
        }
        return orderItem;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public OrderItem create(@RequestBody OrderItem orderItem) {
        return orderItemDao.create(orderItem);
    }

    @PutMapping(path = "/{id}")
    public OrderItem update(@RequestBody OrderItem orderItem, @PathVariable int id) {
        OrderItem oldOrderItem = orderItemDao.getById(id);
        if(oldOrderItem == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order item not found");
        }
        orderItem.setId(id);
        return orderItemDao.update(orderItem);
    }

    @DeleteMapping(path = "/{id}")
    public int delete(@PathVariable int id) {
        int affectedRows = orderItemDao.delete(id);
        if(affectedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order item not found");
        }
        return affectedRows;
    }
}
