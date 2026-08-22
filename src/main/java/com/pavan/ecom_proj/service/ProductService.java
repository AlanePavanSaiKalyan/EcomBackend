package com.pavan.ecom_proj.service;

import com.pavan.ecom_proj.model.Product;
import com.pavan.ecom_proj.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@Service
public class ProductService {
    ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProduct(int id){
        return productRepository.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile multipartFile) throws IOException {
        product.setImageName(multipartFile.getOriginalFilename());
        product.setImageType(multipartFile.getContentType());
        product.setImageData(multipartFile.getBytes());
        return productRepository.save(product);
    }

    public Product updateProduct(int prodId, Product product, MultipartFile file) throws IOException{
        product.setImageType(file.getContentType());
        product.setImageData(file.getBytes());
        product.setImageName(file.getOriginalFilename());
        return productRepository.save(product);
    }

    public void deleteProduct(int prodId) {
        productRepository.deleteById(prodId);
    }

    public List<Product> getProducts(String keyword) {
        return productRepository.searchKeyword(keyword);
    }
}
