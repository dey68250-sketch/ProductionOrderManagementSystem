package org.productionordersystem.service;

import org.productionordersystem.entity.Product;
import org.productionordersystem.exception.ResourceNotFoundException;
import org.productionordersystem.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Product not found with id " + id));
    }

    public Product updateProduct(Long id,Product product){
        Product product1 = productRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Product not found with id: "+ id));

        product1.setName(product.getName());
        product1.setPrice(product.getPrice());
        product1.setStockQuantity(product.getStockQuantity());

        return productRepository.save(product1);
    }

    public void deleteProduct(Long id){
        Product product = productRepository.findById(id).orElseThrow(() ->
                new  ResourceNotFoundException("Product not found with id " + id));

        productRepository.delete(product);
    }
}
