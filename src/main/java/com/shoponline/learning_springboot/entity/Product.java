package com.shoponline.learning_springboot.entity;

import com.shoponline.learning_springboot.base.BaseEntity;
import com.shoponline.learning_springboot.enums.ProductStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    private String name;
    private String description;
    private Double price;
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus status) { this.status = status; }
}
