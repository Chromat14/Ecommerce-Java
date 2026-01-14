package com.chromat.EApp.controller;

import com.chromat.EApp.payload.ProductDTO;
import com.chromat.EApp.payload.ProductResponse;
import com.chromat.EApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RequestMapping("/api")
@RestController
public class ProductController {

    @Autowired
    private ProductService productService;


    //addProduct
    @PostMapping("/admin/categories/{categoryID}/product")
    public ResponseEntity<ProductDTO> addProduct(
            @PathVariable Long categoryID,
            @RequestBody ProductDTO productDTO
    ){

        ProductDTO savedProduct = productService.addProduct(categoryID, productDTO);
        return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);


    }

    //getallproudct
    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts(
            @RequestParam(defaultValue = "5") Integer pageSize,
            @RequestParam (defaultValue = "0") Integer pageNumber,
            @RequestParam (defaultValue = "asc")String  sortDir,
            @RequestParam(defaultValue = "Id")  String sortBy){

        ProductResponse response = productService.getAllProduct(pageNumber,pageSize,sortBy,sortDir);

        return new ResponseEntity<>(response,HttpStatus.OK);

    }

    //getProductbyCategoryID
    @GetMapping("/public/categories/{categoryID}/products")
    public ResponseEntity<ProductResponse> getProductByCategory(
            @PathVariable Long categoryID
            ,@RequestParam(defaultValue = "5") Integer pageSize,
            @RequestParam (defaultValue = "0") Integer pageNumber,
            @RequestParam (defaultValue = "asc")String  sortDir,
            @RequestParam(defaultValue = "Id")  String sortBy){
        ProductResponse response   = productService.getProductByCategory(categoryID,pageSize,pageNumber,sortDir,sortBy);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }

    //getProductByKeyword
    @GetMapping("/public/products/keyword/{keyword}")
    public ResponseEntity<ProductResponse> getProductByKeyword(@PathVariable String keyword,
                                                               @RequestParam(defaultValue = "5") Integer pageSize,
                                                               @RequestParam (defaultValue = "0") Integer pageNumber,
                                                               @RequestParam (defaultValue = "asc")String  sortDir,
                                                               @RequestParam(defaultValue = "Id")  String sortBy){
        ProductResponse response = productService.getProductByKeyword(keyword,pageNumber,pageSize,sortBy,sortDir);
        return  new ResponseEntity<>(response,HttpStatus.FOUND);
    }

    //updateProduct
    @PutMapping("/admin/product/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long productId,@RequestBody ProductDTO productDTO){

        ProductDTO updated  = productService.updateProduct(productDTO,productId);
        return new ResponseEntity<>(updated,HttpStatus.OK);

    }

    //deleteProduct
    @DeleteMapping("/admin/product/{productId}")
    public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long productId){
        ProductDTO deleted = productService.deleteProduct(productId);
        return new ResponseEntity<>(deleted,HttpStatus.OK);

    }




}
/*
@RestController

public class ProductController {
    @Autowired
    private ProductService productService;

    //addProduct
    @PostMapping("/admin/categories/{categoryID}/product")
    public ResponseEntity<ProductDTO> addProduct(
                @PathVariable Long categoryID,
                @RequestBody ProductDTO productDTO

    ){
        ProductDTO savedProduct = productService.addProduct(categoryID, productDTO);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);

    }

    //getallproduct
    @GetMapping("/public/products")

    public ResponseEntity<ProductResponse> getAllProduct(@RequestParam(defaultValue = "0") Integer pageNumber,
                                                   @RequestParam(defaultValue = "5")Integer pageSize,
                                                   @RequestParam(defaultValue = "desc")String sortDir,
                                                   @RequestParam(defaultValue = "id") String sortBy){

        ProductResponse response = productService.getAllProduct(pageNumber, pageSize, sortDir, sortBy);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    //getproduct by categoryID
    @GetMapping("/public/categories/{categoryID}/products")
    public  ResponseEntity<ProductResponse> getProductByCategory(@PathVariable Long categoryID){
        ProductResponse response = productService.getProductByCategory(categoryID);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
    //get products by keyword
    @GetMapping("/public/products/keyword/{keyword}")
    public ResponseEntity<ProductResponse> getProductByKeyword (@PathVariable String keyword){
        ProductResponse response = productService.getProductByKeyword(keyword);
        return  new ResponseEntity<>(response, HttpStatus.FOUND);
    }

    //update product
    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> updateProduct (@PathVariable Long productId, @RequestParam ProductDTO productDTO){
        ProductDTO updated = productService.updateProduct(productDTO, productId);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    //deleteProduct
    @DeleteMapping("/admin/product/{productId}")
    public ResponseEntity<ProductDTO> deleteProduct (@PathVariable Long productId){
        ProductDTO deleted = productService.deleteProduct(productId);
        return new ResponseEntity<>(deleted, HttpStatus.OK);

    }
}
*/