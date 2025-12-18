package org.example.productservice.service;

import org.example.productservice.dto.SortParams;
import org.example.productservice.dto.SortType;
import org.example.productservice.exception.CategoryNotFoundException;
import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.example.productservice.repository.CategoryRepository;
import org.example.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Page<Product> searchProducts(String query, Integer pageNumber, Integer pageSize, List<SortParams> sortParams) {

        Sort sort = null;
        if(sortParams != null && !sortParams.isEmpty()) {
            if (sortParams.get(0).getSortType().equals(SortType.ASC)) {
                sort = sort.by(sortParams.get(0).getSortCriteria());
            } else {
                sort = sort.by(sortParams.get(0).getSortCriteria()).descending();
            }
        }

        for (int i=1;i<sortParams.size();i++) {
            if (sortParams.get(i).getSortType().equals(SortType.ASC)) {
                sort = sort.and(sort.by(sortParams.get(i).getSortCriteria()).ascending());
            }
            else {
                sort = sort.and(sort.by(sortParams.get(i).getSortCriteria()).descending());
            }
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        return productRepository.findByNameContainingIgnoreCase(query,pageable);
    }

    public Page<Product> searchProducts(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return productRepository.findAll(pageable);
    }

    public Page<Product> searchProductsByCategory(
            String query,
            Integer pageNumber,
            Integer pageSize,
            List<SortParams> sortParams )
            throws CategoryNotFoundException
    {

        Sort sort = Sort.unsorted();
        if (sortParams != null && !sortParams.isEmpty()) {
            List<Sort.Order> orders = new ArrayList<>();
            for (SortParams param : sortParams) {
                if (param.getSortCriteria() != null && param.getSortType() != null) {
                    orders.add(
                            new Sort.Order(
                                    param.getSortType() == SortType.DESC ? Sort.Direction.DESC : Sort.Direction.ASC,
                                    param.getSortCriteria()
                            )
                    );
                }
            }
            if (!orders.isEmpty()) {
                sort = Sort.by(orders);
            }
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize,sort);
        Category category = categoryRepository.findByName(query);
        if(category == null) {
            throw new CategoryNotFoundException("Category Not Found");
        }
        return productRepository.findByCategoryId(category.getId(),pageable);
    }

    public Page<Product> searchProductsByCategory(
            String query,
            Integer pageNumber,
            Integer pageSize)
            throws CategoryNotFoundException
    {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Category category = categoryRepository.findByName(query);
        if(category == null) {
            throw new CategoryNotFoundException("Category Not Found");
        }
        return productRepository.findByCategoryId(category.getId(),pageable);
    }
}
