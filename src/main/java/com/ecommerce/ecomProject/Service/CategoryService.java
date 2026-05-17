package com.ecommerce.ecomProject.Service;

import com.ecommerce.ecomProject.Model.Category;
import com.ecommerce.ecomProject.payload.CategoryDTO;
import com.ecommerce.ecomProject.payload.CategoryResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface CategoryService {
    CategoryResponseDTO getAllCategories();
    CategoryDTO createCategory(CategoryDTO categoryDTO);

    void deleteCategory(Long categoryId);

    Category updateCategory(Category category,Long categoryId);
}
