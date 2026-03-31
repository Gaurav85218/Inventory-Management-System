package com.webproject.web.controller;

import com.webproject.web.model.Product;
import com.webproject.web.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin
public class ProductController {
    @Autowired
    ProductService service;
    @RequestMapping("/products")
public List<Product> getProducts() {
    return service.getProducts();
}
@RequestMapping("/products/{prodid}")
public Product getProductById(@PathVariable int prodid) {
        return service.getProductById(prodid);
}
@PostMapping("/products")
public void addProduct(@RequestBody Product prod) {
        service.addProduct(prod);
}
@PutMapping("/products")
    public void updateProduct(@RequestBody Product prod) {
        service.updateProduct(prod);
}
@DeleteMapping("/products/{prodid}")
    public void deleteProduct(@PathVariable int prodid) {
        service.deleteProduct(prodid);
}
}
