package com.aditya.Ecom_backend.Service;

import com.aditya.Ecom_backend.Model.Product;
import com.aditya.Ecom_backend.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Product addProduct(Product p, MultipartFile image) throws IOException {
        p.setImageName(image.getOriginalFilename());
        p.setImageType(image.getContentType());
        p.setImage(image.getBytes());
        return repo.save(p);

    }

    public Product updateProductById(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setImage(imageFile.getBytes());
        product.setImageType(imageFile.getContentType());
        product.setImageName(imageFile.getOriginalFilename());

        return repo.save(product);
    }

    public void deleteProductById(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        System.out.println(keyword);
        return repo.searchProduct(keyword);
    }
}
