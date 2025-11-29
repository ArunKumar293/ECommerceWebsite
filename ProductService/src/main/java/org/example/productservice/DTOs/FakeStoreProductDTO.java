package org.example.productservice.DTOs;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class FakeStoreProductDTO implements Serializable {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private String image;
    private String category;

}
