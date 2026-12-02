package com.flowerstore.service;

import com.flowerstore.entity.Product;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    Page<Product> findAll(int page, int size);
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Optional<Product> findBySlug(String slug);
    Product save(Product product);
    void deleteById(Long id);
    boolean existsBySlug(String slug);
    boolean existsBySlugAndIdNot(String slug, Long id);
    Page<Product> search(String keyword, Integer categoryId, int page, int size);
    Page<Product> searchClient(String keyword, Integer categoryId, BigDecimal minPrice, BigDecimal maxPrice, int page, int size, String sort);
    List<Product> getRelatedProducts(Integer categoryId, Long id);
}
