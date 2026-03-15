package com.shoponline.learning_springboot.service;

import com.shoponline.learning_springboot.dto.ProductRequest;
import com.shoponline.learning_springboot.dto.ProductResponse;
import java.util.List;

public interface ProductService {
    ProductResponse create(ProductRequest request);
    ProductResponse getById(Long id);
    List<ProductResponse> getAll();
    ProductResponse update(Long id, ProductRequest request);
    void delete(Long id);
}
