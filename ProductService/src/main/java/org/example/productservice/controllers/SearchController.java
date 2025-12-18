package org.example.productservice.controllers;

import org.example.productservice.dto.SearchRequestDTO;
import org.example.productservice.exception.CategoryNotFoundException;
import org.example.productservice.models.Product;
import org.example.productservice.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @PostMapping
    public Page<Product> searchProduct(@RequestBody SearchRequestDTO searchRequestDTO){
        return searchService.searchProducts(
                searchRequestDTO.getQuery(),
                searchRequestDTO.getPageNumber(),
                searchRequestDTO.getPageSize(),
                searchRequestDTO.getSortParams());
    }

    @GetMapping
    public Page<Product> searchProducts(
            @RequestParam("pageNumber") int pageNumber,
            @RequestParam("pageSize") int pageSize)
    {
        return searchService.searchProducts(pageNumber,pageSize);
    }

    @PostMapping("/category")
    public Page<Product> getAllProductsByCategory(
            @RequestBody SearchRequestDTO searchRequestDTO)
            throws CategoryNotFoundException
    {
        return searchService.searchProductsByCategory(
                searchRequestDTO.getQuery(),
                searchRequestDTO.getPageNumber(),
                searchRequestDTO.getPageSize(),
                searchRequestDTO.getSortParams());
    }

    @GetMapping("/category")
    public Page<Product> getAllProductsByCategory(
            @RequestParam("query") String query,
            @RequestParam("pageNumber") int pageNumber,
            @RequestParam("pageSize") int pageSize)
            throws CategoryNotFoundException
    {
        return searchService.searchProductsByCategory(query,pageNumber,pageSize);
    }
}
