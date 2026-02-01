package com.aditya.Ecom_backend.Controller;

import com.aditya.Ecom_backend.Model.Product;
import com.aditya.Ecom_backend.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173/")    //used to allow cross origin resource sharing (CORS)
@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){  //response entity is the respose body with all status and body
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
        Product p = service.getProductById(id);
        if(p!=null)
            return new ResponseEntity<>(service.getProductById(id),HttpStatus.OK);
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product , @RequestPart MultipartFile imageFile){

        try{
            Product p1 = service.addProduct(product,imageFile);
            return new ResponseEntity<>(p1,HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int id){
        Product product = service.getProductById(id);
        byte[] imageFile = product.getImage();
        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProductById(@PathVariable int id ,@RequestPart Product product , @RequestPart MultipartFile imageFile){
        try{
            Product p1 = service.updateProductById(id,product,imageFile);
            return ResponseEntity.ok().body(p1);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProductById(@PathVariable int id){
        Product p1 = service.getProductById(id);
        if(p1!=null){
            service.deleteProductById(id);
            return new ResponseEntity<>("Deleted" ,HttpStatus.OK) ;
        }else{
            return new ResponseEntity<>("Product Not present" , HttpStatus.NOT_FOUND);
        }

    }
    @GetMapping("products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        List<Product> products = service.searchProduct(keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
}
