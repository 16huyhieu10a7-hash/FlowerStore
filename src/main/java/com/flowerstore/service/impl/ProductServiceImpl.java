package com.flowerstore.service.impl;

import com.flowerstore.entity.Product;
import com.flowerstore.repository.ProductRepository;
import com.flowerstore.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Page<Product> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        return productRepository.findAll(pageable);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Optional<Product> findBySlug(String slug) {
        return productRepository.findBySlug(slug);
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return productRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsBySlugAndIdNot(String slug, Long id) {
        return productRepository.existsBySlugAndIdNot(slug, id);
    }

    @Override
    public Page<Product> search(String keyword, Integer categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        String kw = (keyword != null && !keyword.trim().isEmpty()) ? keyword.trim() : null;
        return productRepository.search(kw, categoryId, pageable);
    }

    @Override
    public Page<Product> searchClient(String keyword, Integer categoryId, BigDecimal minPrice, BigDecimal maxPrice, int page, int size, String sort) {
        Sort sortObj = Sort.by(Sort.Direction.DESC, "id");
        if ("price-asc".equalsIgnoreCase(sort)) {
            sortObj = Sort.by(Sort.Direction.ASC, "price");
        } else if ("price-desc".equalsIgnoreCase(sort)) {
            sortObj = Sort.by(Sort.Direction.DESC, "price");
        }
        Pageable pageable = PageRequest.of(page, size, sortObj);
        String kw = (keyword != null && !keyword.trim().isEmpty()) ? keyword.trim() : null;
        return productRepository.searchClient(kw, categoryId, minPrice, maxPrice, pageable);
    }

    @Override
    public List<Product> getRelatedProducts(Integer categoryId, Long id) {
        if (categoryId == null || id == null) {
            return Collections.emptyList();
        }
        return productRepository.findRelatedProducts(categoryId, id, PageRequest.of(0, 4));
    }
}
