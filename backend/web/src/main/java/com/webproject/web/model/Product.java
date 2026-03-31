package com.webproject.web.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
@Entity
public class Product {
    @Id
    private int prodid;
    private String prodname;
    private int prodquantity;
    private int prodprice;
    public int getId() {
        return prodid;
    }
    public Product(){

    }
}
