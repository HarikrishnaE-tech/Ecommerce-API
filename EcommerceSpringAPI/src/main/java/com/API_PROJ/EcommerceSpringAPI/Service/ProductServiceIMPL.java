package com.API_PROJ.EcommerceSpringAPI.Service;

import com.API_PROJ.EcommerceSpringAPI.DTO.ProductDTO;
import com.API_PROJ.EcommerceSpringAPI.Model.Product;
import com.API_PROJ.EcommerceSpringAPI.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceIMPL implements ProductService {

    @Autowired
    ProductDTO productDTO;

    @Autowired
    ProductRepo productRepo;



    @Override
    public String addProduct(Product product) {
        Boolean exist= productRepo.findAll()
                .stream()
                .anyMatch(p-> p.getProdid().equals(product.getProdid()));
        if(exist==true){
            throw new ResponseStatusException(HttpStatus.FOUND,"Product already exist");
        }else{
            productRepo.save(product);
        }
        return "product saved successfully";
    }

    @Override
    public List<ProductDTO> getAllProduct() {
        List<Product> lprod=productRepo.findAll();
        if(lprod.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"no data available");

        }else{
            return lprod.stream()
                    .map(p -> new ProductDTO(
                            p.getProdid(),
                            p.getProductname(),
                            p.getProd_description(),
                            p.getPrice(),
                            p.getStock()))
                    .collect(Collectors.toList());
        }


    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product= productRepo.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"no id is available"));
        return new ProductDTO(product.getProdid(),product.getProductname(),product.getProd_description(),product.getPrice(),product.getStock());

    }

    @Override
    public String deleteProduct(Long id) {
      if(!productRepo.existsById(id)){
          throw new ResponseStatusException(HttpStatus.NOT_FOUND,"id is not avilable");

        }else{
          productRepo.deleteById(id);
      }
      return "deleted successfully";
    }

    @Override
    public ProductDTO updateProduct(Long id, Product product) {
        return productRepo.findById(id)
                .map(existing -> {
                    existing.setProductname(product.getProductname());
                    existing.setProd_description(product.getProd_description());
                    existing.setPrice(product.getPrice());
                    existing.setStock(product.getStock());
                    productRepo.save(existing);
                    return new ProductDTO( existing.getProdid(),  existing.getProductname(),existing.getProd_description(),existing.getPrice(),existing.getStock());
                })
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.CONFLICT,"updation didnt happened"));
    }
        }




