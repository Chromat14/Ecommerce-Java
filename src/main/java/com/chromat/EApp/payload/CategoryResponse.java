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


}
