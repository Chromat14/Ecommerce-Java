package com.chromat.EApp.service;

import com.chromat.EApp.entity.Category;
import com.chromat.EApp.payload.CategoryDTO;
import com.chromat.EApp.payload.CategoryResponse;
import com.chromat.EApp.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryService {

    //Dependency injection for category repository
    @Autowired
    private  CategoryRepository catRepo;

    @Autowired
    private ModelMapper modelMapper;

    //getAllCategories
    public CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortDir, String sortBy){
        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable= PageRequest.of(pageNumber, pageSize, sort);
        Page<Category> categoryPage = catRepo.findAll(pageable);
        List<Category> categories= categoryPage.getContent();
        if(categories.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Categories not created yet.");

        List<CategoryDTO> categoryDTOS= categories.stream().map(category -> modelMapper.map(category, CategoryDTO.class) ).toList();
       // return catRepo.findAll();
        CategoryResponse response = new CategoryResponse();
        response.setContent(categoryDTOS);
        response.setPageNumber(categoryPage.getNumber());
        response.setPageSize(categoryPage.getSize());
        response.setTotalElements(categoryPage.getTotalElements());
        response.setTotalPages(categoryPage.getTotalPages());
        response.setLastPage(categoryPage.isLast());
        return response;
    }
    //getCategory
    public CategoryDTO getCategory(Long id) {
        Category category = catRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Id not found"));
        CategoryDTO categoryDTO = modelMapper.map(category, CategoryDTO.class);
        return categoryDTO;
        //return catRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Id not found"));
    }

    //createCategory
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category = modelMapper.map(categoryDTO, Category.class);
        Category existing = catRepo.findByName(category.getName());
        if(existing != null) throw new ResponseStatusException(HttpStatus.CONFLICT, "Category already exist");
        catRepo.save(category);
        return modelMapper.map(category, CategoryDTO.class);
    }

    //updateCategory
    public CategoryDTO updateCategory(Long id, CategoryDTO newCategory){
        Category existing = catRepo.findById(id).orElseThrow(()-> new ResponseStatusException (HttpStatus.NOT_FOUND,"Id not found"));
        existing.setName(newCategory.getName());
        existing.setDescription(newCategory.getDescription());
        catRepo.save(existing);
        return modelMapper.map(existing, CategoryDTO.class);
    }
    //deleteCategory
    public String deleteCategory(Long id){
        Category existing= catRepo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.OK,"Id not found"));
        catRepo.deleteById(id);
        return "The category of id"+id+" is deleted.";
    }
}
