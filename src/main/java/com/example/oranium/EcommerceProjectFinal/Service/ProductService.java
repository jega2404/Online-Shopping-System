package com.example.oranium.EcommerceProjectFinal.Service;

import com.example.oranium.EcommerceProjectFinal.Model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(int id);
    Product save(Product product);
    void deleteById(int id);
    Product findByProductName(String productName);

    Product getProductById(int id);


    public List<Product> searchProducts(String query) ;
}
