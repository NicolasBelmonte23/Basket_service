package dev.java.ecommerce.basketservice.client;

import dev.java.ecommerce.basketservice.client.response.PlatzProductResponse;
import dev.java.ecommerce.basketservice.exceptions.CustomErrorDecoder;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "PletziStroreClient", url = "${basket.client.platzi}", configuration = {CustomErrorDecoder.class})
public interface PlatzStoreClient {
    @GetMapping("/products")
    List<PlatzProductResponse> getAllProducts();

    @GetMapping("/products/{id}")
    PlatzProductResponse getAllProductsById(@PathVariable Long id);

}

