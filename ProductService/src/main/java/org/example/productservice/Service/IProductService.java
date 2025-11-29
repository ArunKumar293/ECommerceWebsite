package org.example.productservice.Service;

import org.example.productservice.Exception.DeletionUnsuccessfull;
import org.example.productservice.Models.Product;

import java.util.List;

public interface IProductService {

    Product getProductById(Long id);
    List<Product> getAllProducts();
    Product addProduct(Product product);
    Product updateProduct(Long id,Product product);
    void deleteProduct(Long productId) throws DeletionUnsuccessfull;

    Product getProductByUserIdAndProductId(Long userId, Long productId);
}
