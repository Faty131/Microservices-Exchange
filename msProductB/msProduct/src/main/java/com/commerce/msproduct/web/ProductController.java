package com.commerce.msproduct.web;

import com.commerce.msproduct.dto.ProductReqDto;
import com.commerce.msproduct.dto.ProductResDto;
import com.commerce.msproduct.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ProductResDto getProduct(@PathVariable long id) {
        return productService.getProductById(id);
    }

    @GetMapping("/all")
    public List<ProductResDto> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/add")
    public ProductResDto addProduct(@RequestBody ProductReqDto productReqDto) {
        return productService.addProduct(productReqDto);
    }

    @PutMapping("/update/{id}")
    public ProductResDto updateProduct(@PathVariable Long id, @RequestBody ProductReqDto productReqDto) {
        return productService.updateProduct(id, productReqDto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
