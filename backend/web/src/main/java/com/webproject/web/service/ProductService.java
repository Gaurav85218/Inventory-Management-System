package com.webproject.web.service;

import com.webproject.web.model.Product;
import com.webproject.web.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;
import  java.util.List;
@Service
public class ProductService {
    @Autowired
    ProductRepo repo;
//    List<Product> products=new ArrayList<>(Arrays.asList(
//            new Product(101,"Iphone",50000),
//            new Product(102,"camera",70000),
//            new Product(103,"mic",40000)));
    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductById(int prodid) {
    return repo.findById(prodid).orElse(new Product());
    }
    public void addProduct(Product prod) {
        repo.save(prod);
    }

    public void updateProduct(Product prod) {

            repo.save(prod);
    }

    public void deleteProduct(int prodid) {
      repo.deleteById(prodid);
    }
}
