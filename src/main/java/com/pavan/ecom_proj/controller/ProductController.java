package com.pavan.ecom_proj.controller;

import com.pavan.ecom_proj.model.Product;
import com.pavan.ecom_proj.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    ProductService productService;

    public ProductController(ProductService productService){
        this.productService=productService;
    }

    @RequestMapping("/getProducts")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    @RequestMapping("/product/{prodId}")
    public ResponseEntity<Product> getProduct(@PathVariable int prodId){
        Product product = productService.getProduct(prodId);
        if(product != null){
           return  new ResponseEntity<>(product,HttpStatus.OK);
        }
        else {
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
       try{
           Product product1 = productService.addProduct(product,imageFile);
           return new ResponseEntity<>(product1,HttpStatus.CREATED);
       }catch(Exception e){
           return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int productId){
        Product product = productService.getProduct(productId);
        byte[] img = product.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(img);
    }

    @PutMapping("/product/{prodId}")
    public ResponseEntity<String> updateProduct(@PathVariable int prodId, @RequestPart Product product,@RequestPart MultipartFile file){
        Product product1 = null;
        try{
            product1=productService.updateProduct(prodId,product,file);

        }catch(Exception e){
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
        }
        if(product1!=null){
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/product/{prodId}")
    public ResponseEntity<String> deleteProduct(@PathVariable int prodId){
    Product product=productService.getProduct(prodId);
    if(product!=null){
        productService.deleteProduct(prodId);
        return  new ResponseEntity<>("Deleted",HttpStatus.OK);
    }
    else{
        return new ResponseEntity<>("Failed to Delete",HttpStatus.BAD_REQUEST);
    }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
        List<Product> products= productService.getProducts(keyword);
        return  new ResponseEntity<>(products,HttpStatus.OK);
    }
}
