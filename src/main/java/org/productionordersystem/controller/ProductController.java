package org.productionordersystem.controller;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.productionordersystem.entity.Product;
import org.productionordersystem.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product){
        Product product1 =  productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product1);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> product =  productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id){
        Product product =  productService.getProductById(id);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,@Valid @RequestBody Product product){
        Product product1 =  productService.updateProduct(id,product);
        return ResponseEntity.status(HttpStatus.OK).body(product1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}
