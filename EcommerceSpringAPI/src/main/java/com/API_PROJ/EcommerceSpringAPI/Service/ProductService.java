package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.DTO.ProductDTO;
import com.API_PROJ.EcommerceSpringAPI.Model.Product;

import java.util.List;

public interface ProductService {

 public String addProduct(Product product);

 public List<ProductDTO> getAllProduct();

 public  ProductDTO getProductById(Long id);

 public String deleteProduct(Long id);

 public ProductDTO updateProduct(Long id, Product product);





}
