package org.example.productservice.service;

import org.example.productservice.dto.RoleDTO;
import org.example.productservice.dto.UserDTO;
import org.example.productservice.dto.UserRoleDTO;
import org.example.productservice.exception.ProductNotFoundException;
import org.example.productservice.models.Product;
import org.example.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
//@Primary
public class ProductService implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private RestTemplate loadBalancedRestTemplate;

    @Override
    public Product getProductById(Long id) throws ProductNotFoundException {
        return productRepository.findById(id).orElseThrow( () -> new ProductNotFoundException("Product Not Found"));
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id,Product product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }

    @Override
    public Product getProductByUserIdAndProductId(Long userId, Long productId) throws ProductNotFoundException {

        Optional<Product> productOptional = productRepository.findById(productId);

        if (productOptional.isEmpty()) {
            throw new ProductNotFoundException("Product Not Found");
        }
        UserRoleDTO userRoleDTO = loadBalancedRestTemplate.getForEntity(
                        "http://USERAUTHSERVICE/users/roles/{userId}",
                        UserRoleDTO.class,
                        userId)
                .getBody();

        UserDTO user = userRoleDTO.getUser();
        List<RoleDTO> roles = userRoleDTO.getRoles();

        for(RoleDTO role : roles){
            if(role.getRole().equals("Admin")){
                System.out.println(role.getRole());
                return productOptional.get();

            }
        }
        throw new ProductNotFoundException("Product Not Found");
    }
}
