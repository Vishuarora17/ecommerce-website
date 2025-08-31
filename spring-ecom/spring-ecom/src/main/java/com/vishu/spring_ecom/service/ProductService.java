package com.vishu.spring_ecom.service;

import com.vishu.spring_ecom.dto.ProductDTO;
import com.vishu.spring_ecom.model.Product;
import com.vishu.spring_ecom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepository;

    public  void deleteProduct(int id) {
        productRepository.deleteById(id);
    }


    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product getProductById(int id)
    {
        return productRepository.findById(id).orElse(new Product());
    }



    public Product AddProduct(ProductDTO dto, MultipartFile imageFile) throws IOException {
        Product product;
        if (dto.getId() > 0) {
            product = productRepository.findById(dto.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + dto.getId()));
        } else {
            product = new Product();
        }

        product.setName(dto.getName());
        product.setBrand(dto.getBrand());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(dto.getCategory());
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            Date date = formatter.parse(String.valueOf(dto.getReleaseDate()));
            product.setReleaseDate(date);
        } catch (Exception e) {
            product.setReleaseDate(new Date());
        }

        product.setProductAvailable(dto.isProductAvailable());
        product.setStockQuantity(dto.getStockQuantity());

        if (imageFile != null && !imageFile.isEmpty()) {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
        }

        return productRepository.save(product);
    }


    public Product Updateproduct(Product dto, MultipartFile imageFile) throws IOException {
        Product product = productRepository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + dto.getId()));
        product.setName(dto.getName());
        product.setBrand(dto.getBrand());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(dto.getCategory());
        try {
            if (dto.getReleaseDate() != null) {
                product.setReleaseDate(dto.getReleaseDate());
            }
        } catch (Exception e) {
            product.setReleaseDate(new Date()); // fallback to current date
        }
        product.setProductAvailable(dto.isProductAvailable());
        product.setStockQuantity(dto.getStockQuantity());
        // Update image only if a new image is uploaded
        if (imageFile != null && !imageFile.isEmpty()) {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
        }
        return productRepository.save(product);
    }

    public List<Product> Search(String keyword) {
        return productRepository.searchProducts(keyword);
    }
}
