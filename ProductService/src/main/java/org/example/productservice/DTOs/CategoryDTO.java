package org.example.productservice.DTOs;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CategoryDTO {

    private Long id;

    private String name;

    private String description;
}
