package com.chromat.EApp.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponse {
    //main content of response body
    private List<CategoryDTO> content;
    //other required parameters for presentation layer
    //Pagination metadata
    private Integer pageSize;
    private Integer pageNumber;
    private Integer totalPages;
    private Long totalElements;
    private Boolean lastPage;
}
