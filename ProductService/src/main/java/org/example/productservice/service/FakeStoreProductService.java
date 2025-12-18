package org.example.productservice.service;

import org.example.productservice.client.FakeStoreAPIClient;
import org.example.productservice.dto.FakeStoreProductDTO;
import org.example.productservice.exception.DeletionUnsuccessfull;
import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Primary
public class FakeStoreProductService implements IProductService {

    @Autowired
    private FakeStoreAPIClient fakeStoreAPIClient;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public Product FakeStoreProductDTOToProduct(FakeStoreProductDTO fakeStoreProductDTO) {
        Product product = new Product();
        product.setId(fakeStoreProductDTO.getId());
        product.setName(fakeStoreProductDTO.getTitle());
        product.setDescription(fakeStoreProductDTO.getDescription());
        product.setPrice(fakeStoreProductDTO.getPrice());
        product.setImageUrl(fakeStoreProductDTO.getImage());

        Category category = new Category();
        category.setName(fakeStoreProductDTO.getCategory());
        product.setCategory(category);

        return product;
    }

    public FakeStoreProductDTO ProductToFakeStoreProductDTO(Product product) {
        FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
        fakeStoreProductDTO.setId(product.getId());
        fakeStoreProductDTO.setTitle(product.getName());
        fakeStoreProductDTO.setDescription(product.getDescription());
        fakeStoreProductDTO.setPrice(product.getPrice());
        fakeStoreProductDTO.setImage(product.getImageUrl());
        if (product.getCategory() != null) {
            fakeStoreProductDTO.setCategory(product.getCategory().getName());
        }
        return fakeStoreProductDTO;
    }

    @Override
    public Product getProductById(Long id) {

        FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();

        System.out.println("checking cache");

        fakeStoreProductDTO = (FakeStoreProductDTO)redisTemplate.opsForHash().get("PRODUCTS",id.toString());

        System.out.println("checked cache");

        if(fakeStoreProductDTO == null){

            System.out.println("checking API call");

            fakeStoreProductDTO = fakeStoreAPIClient.getProductById(id);

            System.out.println("API call done");

            if(fakeStoreProductDTO != null){
                redisTemplate.opsForHash().put("PRODUCTS",id.toString(),fakeStoreProductDTO);
                return FakeStoreProductDTOToProduct(fakeStoreProductDTO);
            }
            return null;
        }
        return FakeStoreProductDTOToProduct(fakeStoreProductDTO);
    }

    @Override
    public List<Product> getAllProducts() {

        List<FakeStoreProductDTO> fakeStoreProductDTOS = fakeStoreAPIClient.getProducts();

        List<Product> products = new ArrayList<>();
        for (FakeStoreProductDTO fakeStoreProductDTO : fakeStoreProductDTOS){
            products.add(FakeStoreProductDTOToProduct(fakeStoreProductDTO));
        }
        return products;
    }

    @Override
    public Product addProduct(Product product) {

        FakeStoreProductDTO fakeStoreProductDTO = ProductToFakeStoreProductDTO(product);

        FakeStoreProductDTO addedFakeStoreProductDTO = fakeStoreAPIClient.addProduct(fakeStoreProductDTO);

        return FakeStoreProductDTOToProduct(addedFakeStoreProductDTO);
    }

    @Override
    public Product updateProduct(Long id,Product product) {

        FakeStoreProductDTO fakeStoreProductDTO = ProductToFakeStoreProductDTO(product);

        FakeStoreProductDTO updatedFakeStoreProductDTO = fakeStoreAPIClient.updateProduct(id,fakeStoreProductDTO);

        return FakeStoreProductDTOToProduct(updatedFakeStoreProductDTO);
    }

    @Override
    public void deleteProduct(Long id) throws DeletionUnsuccessfull {

        try {
            FakeStoreProductDTO fakeStoreProductDTO = fakeStoreAPIClient.deleteProduct(id);
        }
        catch (Exception e){
            throw new DeletionUnsuccessfull("Could not Delete the Product!");
        }

    }

    @Override
    public Product getProductByUserIdAndProductId(Long userId, Long productId) {
        return null;
    }
}
