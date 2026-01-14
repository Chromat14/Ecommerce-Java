package com.chromat.EApp.service;

import com.chromat.EApp.entity.Category;
import com.chromat.EApp.entity.Product;
import com.chromat.EApp.payload.CategoryResponse;
import com.chromat.EApp.payload.ProductDTO;
import com.chromat.EApp.payload.ProductResponse;
import com.chromat.EApp.repository.CategoryRepository;
import com.chromat.EApp.repository.ProductRepository;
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
public class ProductService {

    @Autowired
    private CategoryRepository catRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ProductRepository prodRepo;


    //handler methods

    //addProduct
    public ProductDTO addProduct(Long categoryID, ProductDTO productDTO){

        Category category = catRepo.findById(categoryID).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Not Found")
        );

        Product product = modelMapper.map(productDTO,Product.class);
        product.setCategory(category);
        double discountedPrice = product.getPrice()-(product.getDiscount()/100 *product.getPrice());
        product.setDiscountedPrice(discountedPrice);
        product.setImage("defaultImage");
        Product savedProduct = prodRepo.save(product);
        return modelMapper.map(savedProduct, ProductDTO.class);
    }


    //get all product
    public ProductResponse getAllProduct(Integer pageNumber, Integer pageSize, String sortBy, String sortDir){
        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sort);
        Page<Product> productPage =   prodRepo.findAll(pageable);
        List<Product> products = productPage.getContent();
        List<ProductDTO> productDTOS = products.stream().map(
                product -> modelMapper.map(product,ProductDTO.class)
        ).toList();
        ProductResponse response = new ProductResponse();
        response.setContent(productDTOS);
        response.setTotalElements(productPage.getTotalElements());
        response.setPageSize(productPage.getSize());
        response.setLastPage(productPage.isLast());
        response.setPageNumber(productPage.getNumber());
        response.setTotalPages(productPage.getTotalPages());
        return response;

    }

    //get product by Category
    public ProductResponse getProductByCategory(Long categoryID, Integer pageSize, Integer pageNumber, String sortDir, String sortBy){

        Category category = catRepo.findById(categoryID).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found")
        );
        Sort sort  = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sort);
        Page<Product> productPage = prodRepo.findByCategoryOrderByPriceDesc(category,pageable);
        List<Product> products = productPage.getContent();
        List<ProductDTO> productDTOS = products.stream().map(product ->
                modelMapper.map(product,ProductDTO.class)).toList();

        ProductResponse response = new ProductResponse();
        response.setContent(productDTOS);
        response.setTotalElements(productPage.getTotalElements());
        response.setPageSize(productPage.getSize());
        response.setLastPage(productPage.isLast());
        response.setPageNumber(productPage.getNumber());
        response.setTotalPages(productPage.getTotalPages());

        return response;

    }

    //search product by Keyword
    public ProductResponse getProductByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortDir){
        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sort);
        Page<Product> productPage = prodRepo.findByNameLikeIgnoreCase('%'+keyword+'%',pageable);
        List<Product> products = productPage.getContent();
        List<ProductDTO> productDTOS = products.stream().map(
                product -> modelMapper.map(product,ProductDTO.class)
        ).toList();

        ProductResponse response = new ProductResponse();
        response.setContent(productDTOS);
        response.setTotalElements(productPage.getTotalElements());
        response.setPageSize(productPage.getSize());
        response.setLastPage(productPage.isLast());
        response.setPageNumber(productPage.getNumber());
        response.setTotalPages(productPage.getTotalPages());
        return  response;
    }

    //update product
    public ProductDTO updateProduct(ProductDTO productDTO, Long productId){
        Product product = modelMapper.map(productDTO,Product.class);
        Product existing  = prodRepo.findById(productId).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found")
        );

        existing.setPrice(product.getPrice());
        existing.setDiscount(product.getDiscount());
        existing.setQuantity(product.getQuantity());
        existing.setDiscountedPrice(product.getDiscountedPrice());
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        Product saved =  prodRepo.save(existing);
        return modelMapper.map(saved, ProductDTO.class);

    }


    //delete Product
    public ProductDTO deleteProduct(Long productID){
        Product product = prodRepo.findById(productID).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product Not Found")
        );

        prodRepo.delete(product);
        return  modelMapper.map(product, ProductDTO.class);

    }





}


























/* @Service
public class ProductService {
    @Autowired
    private CategoryRepository catRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ProductRepository prodRepo;


    //handler methods

    //add product
    public ProductDTO addProduct(Long categoryID, ProductDTO productDTO ){
        Category category= catRepo.findById(categoryID).orElseThrow(
                    ()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found"));

        Product product = modelMapper.map(productDTO, Product.class);
        product.setCategory(category);

        double discounted_price = product.getPrice()- (product.getPrice() * product.getDiscount()/100);
        product.setDiscount(discounted_price);
        product.setImage("defaultImage");
        Product savedProduct = prodRepo.save(product);

        return modelMapper.map(savedProduct, ProductDTO.class);

    }

    //getallProducts
    public ProductResponse getAllProduct(Integer pageNumber, Integer pageSize, String sortDir, String sortBy){
        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable= PageRequest.of(pageNumber, pageSize, sort);
        Page<Product> productPage = prodRepo.findAll(pageable);

        List<Product> products = prodRepo.findAll();
        if(products.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not added yet.");
        List<ProductDTO> productDTOS = products.stream().map(
                product-> modelMapper.map(product, ProductDTO.class)
        ).toList();
        ProductResponse response = new ProductResponse();
        response.setContent(productDTOS);
        response.setPageNumber(productPage.getNumber());
        response.setPageSize(productPage.getSize());
        response.setTotalElements(productPage.getTotalElements());
        response.setTotalPages(productPage.getTotalPages());
        response.setLastPage(productPage.isLast());
        return  response;

    }

    //get product by Category
    public ProductResponse getProductByCategory(Long categoryID){
        Category category = catRepo.findById(categoryID).orElseThrow(()-> new ResponseStatusException((HttpStatus.NOT_FOUND , "Category not found")));
        List<Product> products = prodRepo.findByCategoryOrderByPriceDesc(category);
        List<ProductDTO> productDTOS = products.stream().map(product -> modelMapper.map(product, ProductDTO.class)).toList();
        ProductResponse response = new ProductResponse();
        response.setContent(productDTOS);
        return response;
    }

    //search product by keyword
    public ProductResponse getProductByKeyword(String keyword){
        List <Product> products = prodRepo.findByNameLikeIgnoreCase('%'+keyword+"%");
        List<ProductDTO> productDTOS = products.stream().map(
                  product -> modelMapper.map(product, ProductDTO.class)).toList();

        ProductResponse response = new ProductResponse();
        response.setContent(productDTOS);
        return response;
    }

    //update product
    public ProductDTO updateProduct (ProductDTO productDTO, Long productId){
        Product product = modelMapper.map(productDTO, Product.class);
        Product existing = prodRepo.findById(productId).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found.")
        );
        existing.setPrice(product.getPrice());
        existing.setDiscount(product.getDiscount());
        existing.setQuantity(product.getQuantity());
        existing.setDiscountedPrice(product.getDiscountedPrice());
        existing.setName(existing.getName());
        existing.setDescription(existing.getDescription());

        Product saved = prodRepo.save(existing);
        return modelMapper.map(saved, ProductDTO.class);
    }

    //delete Product
    public ProductDTO deleteProduct(Long productID){
        Product product = prodRepo.findById(productID).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found")
        );
        prodRepo.delete(product);
        return modelMapper.map(product, ProductDTO.class);
    }
}*/
