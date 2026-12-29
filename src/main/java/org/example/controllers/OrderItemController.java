package org.example.controllers;

import org.example.daos.OrderItemDao;
import org.example.models.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * Controller for order items.
 * This class is responsible for handling all HTTP requests related to order items.
 *
 * @author Susan Ramos
 */
@RestController
@CrossOrigin
@RequestMapping("/api/order-items")
public class OrderItemController {
    /**
     * The order item data access object.
     */
    @Autowired
    private OrderItemDao orderItemDao;

    /**
     * Gets all order items.
     *
     * @return A list of all order items.
     */
    @GetMapping
    public List<OrderItem> getAll() {
        return orderItemDao.getAll();
    }

    /**
     * Gets an order item by its ID.
     *
     * @param id The ID of the order item.
     * @return The order item with the given ID.
     */
    @GetMapping(path = "/{id}")
    public OrderItem get(@PathVariable int id) {
        OrderItem orderItem = orderItemDao.getById(id);
        if(orderItem == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order item not found");
        }
        return orderItem;
    }

    /**
     * Creates a new order item.
     *
     * @param orderItem The order item to create.
     * @return The created order item.
     */
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public OrderItem create(@RequestBody OrderItem orderItem) {
        return orderItemDao.create(orderItem);
    }

    /**
     * Updates a specific order item.
     *
     * @param orderItem The updated order item details.
     * @param id The ID of the order item.
     * @return The updated order item.
     */
    @PutMapping(path = "/{id}")
    public OrderItem update(@RequestBody OrderItem orderItem, @PathVariable int id) {
        OrderItem oldOrderItem = orderItemDao.getById(id);
        if(oldOrderItem == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order item not found");
        }
        orderItem.setId(id);
        return orderItemDao.update(orderItem);
    }

    /**
     * Deletes an order item.
     *
     * @param id The ID of the order item to delete.
     * @return The number of rows affected.
     */
    @DeleteMapping(path = "/{id}")
    public int delete(@PathVariable int id) {
        int affectedRows = orderItemDao.delete(id);
        if(affectedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order item not found");
        }
        return affectedRows;
    }
}
