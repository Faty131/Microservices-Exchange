package com.commerce.msproduct.services;

import com.commerce.msproduct.dto.ProductReqDto;
import com.commerce.msproduct.dto.ProductResDto;

import java.util.List;

public interface ProductService {
    ProductResDto getProductById(Long id);
    List<ProductResDto> getAllProducts();
    ProductResDto addProduct(ProductReqDto product);
    ProductResDto updateProduct(Long id, ProductReqDto product);
    void deleteProduct(Long id);
}
