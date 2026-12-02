package com.flowerstore.repository;

import com.flowerstore.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySlug(String slug);
    boolean existsBySlug(String slug);
    boolean existsBySlugAndIdNot(String slug, Long id);

    @Query("SELECT p FROM Product p WHERE " +
           "(:categoryId IS NULL OR p.category.id = :categoryId) AND " +
           "(:keyword IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "                  OR LOWER(p.slug) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Product> search(@Param("keyword") String keyword,
                         @Param("categoryId") Integer categoryId,
                         Pageable pageable);

    @Query("SELECT p FROM Product p WHERE " +
           "p.active = true AND " +
           "(:categoryId IS NULL OR p.category.id = :categoryId) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:keyword IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "                  OR LOWER(p.slug) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Product> searchClient(@Param("keyword") String keyword,
                               @Param("categoryId") Integer categoryId,
                               @Param("minPrice") BigDecimal minPrice,
                               @Param("maxPrice") BigDecimal maxPrice,
                               Pageable pageable);

    @Query("SELECT p FROM Product p WHERE " +
           "p.active = true AND " +
           "p.category.id = :categoryId AND " +
           "p.id <> :id " +
           "ORDER BY p.id DESC")
    List<Product> findRelatedProducts(@Param("categoryId") Integer categoryId,
                                      @Param("id") Long id,
                                      Pageable pageable);

    long countByActiveTrue();
}
