package com.flowerstore.controller;

import com.flowerstore.entity.Category;
import com.flowerstore.entity.Product;
import com.flowerstore.service.CategoryService;
import com.flowerstore.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping({"", "/", "/index", "/home"})
    public String index(Model model) {
        model.addAttribute("featuredProducts", productService.findAll(0, 8).getContent());
        return "client/index";
    }

    @GetMapping("/products")
    public String products(@RequestParam(value = "category", required = false) String categoryParam,
                           @RequestParam(value = "q", required = false) String keyword,
                           @RequestParam(value = "priceRange", required = false) String priceRange,
                           @RequestParam(value = "sort", defaultValue = "newest") String sort,
                           @RequestParam(value = "page", defaultValue = "0") int page,
                           Model model) {
        Integer categoryId = null;
        Category activeCategory = null;

        if (categoryParam != null && !categoryParam.isBlank()) {
            try {
                categoryId = Integer.parseInt(categoryParam.trim());
                activeCategory = categoryService.findById(categoryId).orElse(null);
            } catch (NumberFormatException e) {
                activeCategory = categoryService.findBySlug(categoryParam.trim()).orElse(null);
                if (activeCategory != null) {
                    categoryId = activeCategory.getId();
                }
            }
        }

        BigDecimal minPrice = null;
        BigDecimal maxPrice = null;
        if ("under-500".equalsIgnoreCase(priceRange)) {
            maxPrice = BigDecimal.valueOf(500000);
        } else if ("500-1000".equalsIgnoreCase(priceRange)) {
            minPrice = BigDecimal.valueOf(500000);
            maxPrice = BigDecimal.valueOf(1000000);
        } else if ("1000-2000".equalsIgnoreCase(priceRange)) {
            minPrice = BigDecimal.valueOf(1000000);
            maxPrice = BigDecimal.valueOf(2000000);
        } else if ("above-2000".equalsIgnoreCase(priceRange)) {
            minPrice = BigDecimal.valueOf(2000000);
        }

        Page<Product> productPage = productService.searchClient(keyword, categoryId, minPrice, maxPrice, page, 12, sort);

        model.addAttribute("productPage", productPage);
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("selectedCategory", categoryParam);
        model.addAttribute("activeCategory", activeCategory);
        model.addAttribute("keyword", keyword);
        model.addAttribute("priceRange", priceRange);
        model.addAttribute("sort", sort);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("totalItems", productPage.getTotalElements());

        return "client/products";
    }

    @GetMapping("/product-detail")
    public String productDetailDefault() {
        return "redirect:/products";
    }

    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable("id") String idOrSlug, Model model) {
        Product product = null;
        try {
            Long id = Long.parseLong(idOrSlug.trim());
            product = productService.findById(id).orElse(null);
        } catch (NumberFormatException e) {
            product = productService.findBySlug(idOrSlug.trim()).orElse(null);
        }

        if (product == null || Boolean.FALSE.equals(product.getActive())) {
            return "redirect:/error/404";
        }

        List<Product> relatedProducts = Collections.emptyList();
        if (product.getCategory() != null) {
            relatedProducts = productService.getRelatedProducts(product.getCategory().getId(), product.getId());
        }

        model.addAttribute("product", product);
        model.addAttribute("relatedProducts", relatedProducts);
        return "client/product-detail";
    }
}
