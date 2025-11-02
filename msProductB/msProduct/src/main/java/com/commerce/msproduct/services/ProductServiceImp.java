package com.commerce.msproduct.services;

import com.commerce.msproduct.dto.ProductReqDto;
import com.commerce.msproduct.dto.ProductResDto;
import com.commerce.msproduct.entities.Product;
import com.commerce.msproduct.mappers.ProductMapper;
import com.commerce.msproduct.repositories.ProductRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImp implements ProductService {
    final ProductRepo productRepo;
    final ProductMapper mapper;

    public ProductServiceImp(ProductRepo productRepo, ProductMapper mapper) {
        this.productRepo = productRepo;
        this.mapper = mapper;
    }

    @Override
    public ProductResDto getProductById(Long id) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
        return mapper.todto(product);
    }

    @Override
    public List<ProductResDto> getAllProducts() {
        List<Product> products = productRepo.findAll();
        return products.stream()
                .map(mapper::todto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResDto addProduct(ProductReqDto product) {
        Product productEntity = mapper.toEntity(product);
        Product saved = productRepo.save(productEntity);
        return mapper.todto(saved);
    }

    @Override
    public ProductResDto updateProduct(Long id, ProductReqDto productReqDto) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
        product.setProductName(productReqDto.getProductName());
        product.setCategory(productReqDto.getCategory());
        product.setPrice(productReqDto.getPrice());
        Product updated = productRepo.save(product);
        return mapper.todto(updated);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
        productRepo.delete(product);
    }
}
