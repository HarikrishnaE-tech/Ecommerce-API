package com.API_PROJ.EcommerceSpringAPI.Controller;

import com.API_PROJ.EcommerceSpringAPI.DTO.ProductDTO;
import com.API_PROJ.EcommerceSpringAPI.Model.Product;
import com.API_PROJ.EcommerceSpringAPI.Repository.ProductRepo;
import com.API_PROJ.EcommerceSpringAPI.Service.ProductService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {


    @Autowired
    ProductService productService;
    @Autowired
    ProductRepo productrepo;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/addproduct")
    public ResponseEntity<String> addProduct(@Valid @RequestBody Product product){
        String string =productService.addProduct(product);
        return new ResponseEntity<>(string, HttpStatus.OK);
    }

    @GetMapping("/productbyid{id}")
    public ResponseEntity< ProductDTO> getProductById(@PathVariable  Long id){
        ProductDTO product=productService.getProductById(id);
        return new ResponseEntity<>(product,HttpStatus.OK);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleteProd{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        String string=productService.deleteProduct(id);
        return new ResponseEntity<>(string,HttpStatus.OK);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/updateproduct{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id,@Valid @RequestBody Product product){
        ProductDTO productdto=productService.updateProduct(id,product);
        return new ResponseEntity<>(productdto, HttpStatus.OK);
    }

    public ResponseEntity<Page<Product>>getAllProduct(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortby,
            @RequestParam(defaultValue = "asc") String Sortdir){

        Sort sort = Sortdir.equalsIgnoreCase("asc") ? Sort.by(sortby).ascending()
                : Sort.by(sortby).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> products = productrepo.findAll(pageable);
        return ResponseEntity.ok(products);






    }







}
