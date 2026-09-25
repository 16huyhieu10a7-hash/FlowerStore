package com.flowerstore.controller.advice;

import com.flowerstore.entity.Category;
import com.flowerstore.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalModelAdvice {

    private final CategoryService categoryService;

    @ModelAttribute("globalCategories")
    public List<Category> getGlobalCategories() {
        return categoryService.findAll();
    }
}
