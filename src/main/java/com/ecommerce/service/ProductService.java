package com.ecommerce.service;

import com.ecommerce.dto.request.ProductRequest;
import com.ecommerce.dto.response.PagedResponse;
import com.ecommerce.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    ProductResponse updateProduct(Long id, ProductRequest request);
    void deleteProduct(Long id);
    ProductResponse getProductById(Long id);
    PagedResponse<ProductResponse> getAllProducts(int page, int size, String sortBy, String direction);
    List<ProductResponse> getProductsByCategory(Long categoryId);
    PagedResponse<ProductResponse> searchProducts(String keyword, int page, int size, String sortBy, String direction);
}
