package org.example.controllers;

import org.example.daos.ProductDao;
import org.example.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductDao productDao;

    @GetMapping
    public List<Product> getAll() {
        return productDao.getAll();
    }

    @GetMapping(path = "/{id}")
    public Product get(@PathVariable int id) {
        Product product = productDao.getById(id);
        if(product == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        return product;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Product create(@RequestBody Product product) {
        return productDao.create(product);
    }

    @PutMapping(path = "/{id}")
    public Product update(@RequestBody Product product, @PathVariable int id) {
        Product oldProduct = productDao.getById(id);
        if(oldProduct == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        product.setId(id);
        return productDao.update(product);
    }

    @DeleteMapping(path = "/{id}")
    public int delete(@PathVariable int id) {
        int affectedRows = productDao.delete(id);
        if(affectedRows == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        return affectedRows;
    }
}
