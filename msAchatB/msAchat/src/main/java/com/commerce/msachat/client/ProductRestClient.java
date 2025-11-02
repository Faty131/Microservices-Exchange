package com.commerce.msachat.client;

import com.commerce.msachat.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="msProduct", url="http://localhost:8081/api/product")
public interface ProductRestClient {

    @GetMapping("/{id}")
    ProductDTO getProductById(@PathVariable Long id);
}
