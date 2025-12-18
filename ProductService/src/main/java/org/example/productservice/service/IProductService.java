package org.example.productservice.service;

import org.example.productservice.exception.DeletionUnsuccessfull;
import org.example.productservice.exception.ProductNotFoundException;
import org.example.productservice.models.Product;

import java.util.List;

public interface IProductService {

    Product getProductById(Long id) throws ProductNotFoundException;
    List<Product> getAllProducts();
    Product addProduct(Product product);
    Product updateProduct(Long id,Product product);
    void deleteProduct(Long productId) throws DeletionUnsuccessfull;

    Product getProductByUserIdAndProductId(Long userId, Long productId) throws ProductNotFoundException;
}
