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

/**
 * Controller for orders.
 * This class is responsible for handling all HTTP requests related to orders.
 *
 * @author Susan Ramos
 */
@RestController
@CrossOrigin
@RequestMapping("/api/orders")
public class OrderController {
    /**
     * The order data access object.
     */
    @Autowired
    private OrderDao orderDao;

    /**
     * Gets all orders.
     *
     * @return A list of all orders.
     */
    @GetMapping
    public List<Order> getAll() {
        return orderDao.getAll();
    }

    /**
     * Gets an order by its ID.
     *
     * @param id The ID of the order.
     * @return The order with the given ID.
     */
    @GetMapping(path = "/{id}")
    public Order get(@PathVariable int id) {
        Order order = orderDao.getById(id);
        if(order == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        return order;
    }

    /**
     * Creates a new order.
     *
     * @param order The order to create.
     * @return The created order.
     */
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Order create(@RequestBody Order order) {
        return orderDao.create(order);
    }

    /**
     * Updates a specific order.
     *
     * @param order The updated order details.
     * @param id The ID of the order.
     * @return The updated order.
     */
    @PutMapping(path = "/{id}")
    public Order update(@RequestBody Order order, @PathVariable int id) {
        Order oldOrder = orderDao.getById(id);
        if(oldOrder == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        order.setId(id);
        return orderDao.update(order);
    }

    /**
     * Deletes an order.
     *
     * @param id The ID of the order to delete.
     * @return The number of rows affected.
     */
    @DeleteMapping(path = "/{id}")
    public int delete(@PathVariable int id) {
        int affectedRows = orderDao.delete(id);
        if(affectedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        return affectedRows;
    }
}
