package com.chromat.EApp.controller;

import com.chromat.EApp.entity.Category;
import com.chromat.EApp.payload.CategoryDTO;
import com.chromat.EApp.payload.CategoryResponse;
import com.chromat.EApp.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService catService;

    @GetMapping("/public/categories")
    public ResponseEntity<CategoryResponse> getall(@RequestParam(defaultValue = "0") Integer pageNumber,
                                                   @RequestParam(defaultValue = "5")Integer pageSize,
                                                   @RequestParam(defaultValue = "desc")String sortDir,
                                                   @RequestParam(defaultValue = "id") String sortBy){
        CategoryResponse categories = catService.getAllCategories(pageNumber, pageSize, sortDir, sortBy);
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }

    @GetMapping("/public/categories/{id}")
    public ResponseEntity<CategoryDTO> getCategory(@PathVariable Long id){
        CategoryDTO category = catService.getCategory(id);
        return new ResponseEntity<>(category,HttpStatus.OK);

    }

    @PostMapping("/admin/categories")
    public ResponseEntity<CategoryDTO> createCategory(@Valid  @RequestBody CategoryDTO category){
        CategoryDTO created =  catService.createCategory(category);
        return new ResponseEntity<>(created,HttpStatus.CREATED);
    }

    @PutMapping("/admin/categories/{id}")
    public ResponseEntity<CategoryDTO> updateCategory(@PathVariable Long id,@RequestBody CategoryDTO category){

        CategoryDTO updatedCategory =  catService.updateCategory(id, category);
        return new ResponseEntity<>(updatedCategory,HttpStatus.OK);
    }


    @DeleteMapping("/admin/categories/{id}")
    public ResponseEntity<String>  deleteCategory(@PathVariable Long id){
        String message =  catService.deleteCategory(id);
        return  new ResponseEntity<>("The item has been deleted",HttpStatus.OK);
    }









}