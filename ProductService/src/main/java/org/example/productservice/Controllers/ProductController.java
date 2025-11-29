package org.example.productservice.Controllers;


import org.example.productservice.DTOs.CategoryDTO;
import org.example.productservice.DTOs.ProductDTO;
import org.example.productservice.Exception.DeletionUnsuccessfull;
import org.example.productservice.Models.Category;
import org.example.productservice.Models.Product;
import org.example.productservice.Service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    public ProductDTO ProductToProductDTO(Product product)
    {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setDescription(product.getDescription());
        productDTO.setPrice(product.getPrice());
        productDTO.setImageURL(product.getImageUrl());

        if(product.getCategory() != null){
            CategoryDTO categoryDTO = new CategoryDTO();
            categoryDTO.setId(product.getCategory().getId());
            categoryDTO.setName(product.getCategory().getName());
            categoryDTO.setDescription(product.getCategory().getDescription());
            productDTO.setCategoryDTO(categoryDTO);
        }

        return productDTO;

    }

    public Product ProductDTOtoProduct(ProductDTO productDTO){
        Product product = new Product();
        product.setId(productDTO.getId());
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setImageUrl(productDTO.getImageURL());
        if(productDTO.getCategoryDTO() != null){
            Category category = new Category();
            category.setId(productDTO.getCategoryDTO().getId());
            category.setName(productDTO.getCategoryDTO().getName());
            category.setDescription(productDTO.getCategoryDTO().getDescription());
            product.setCategory(category);
        }

        return product;
    }

    @GetMapping("/{userId}/{productId}")
    public ProductDTO getProductByUserIdAndProductId(
            @PathVariable Long userId,
            @PathVariable Long productId)
    {
        Product product = productService.getProductByUserIdAndProductId(userId, productId);
        return ProductToProductDTO(product);
    }

    @GetMapping
    public List<ProductDTO> getProducts() {

        List<Product> products = productService.getAllProducts();

        List<ProductDTO> productDTOs = new ArrayList<>();
        for (Product product : products) {
            productDTOs.add(ProductToProductDTO(product));
        }
        return productDTOs;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable Long id) {

        if(id <= 0)
        {
            throw new IllegalArgumentException("Product id must be greater than 0");
        }

        Product product = productService.getProductById(id);

        if(product == null){
            throw new NullPointerException("Product not found");
        }

        ProductDTO productDTO = ProductToProductDTO(product);

        return  new ResponseEntity<>(productDTO, HttpStatus.OK);
    }

    @PostMapping
    public ProductDTO addProduct(@RequestBody ProductDTO productDTO) {
        Product product = ProductDTOtoProduct(productDTO);
        Product addedProduct = productService.addProduct(product);
        if(addedProduct != null){
            return ProductToProductDTO(addedProduct);
        }
        return null;
    }

    @PutMapping("/{id}")
    public ProductDTO updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        Product product = ProductDTOtoProduct(productDTO);
        Product updatedProduct = productService.updateProduct(id,product);
        if(updatedProduct != null){
            return ProductToProductDTO(updatedProduct);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) throws DeletionUnsuccessfull {

        productService.deleteProduct(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

}