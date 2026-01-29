package dev.java.ecommerce.basketservice.service;

import dev.java.ecommerce.basketservice.client.PlatzStoreClient;
import dev.java.ecommerce.basketservice.client.response.PlatzProductResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final PlatzStoreClient platzStoreClient;

    @Cacheable(value = "products")
    public List<PlatzProductResponse> getAllProducts(){
        log.info("Getting all products");
        return platzStoreClient.getAllProducts();
    }

    @Cacheable(value = "products", key = "#productId")
    public PlatzProductResponse getAllProductsById(Long productId){
        log.info("Getting products with id: {}", productId);
        return platzStoreClient.getAllProductsById(productId);
    }

}
