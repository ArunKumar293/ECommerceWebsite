package org.example.productservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SearchRequestDTO {

    private String query;
    private Integer pageNumber;
    private Integer pageSize;
    private List<SortParams> sortParams;
}
