package com.ecommerce.ecomProject.Controller;

import com.ecommerce.ecomProject.Model.Category;
import com.ecommerce.ecomProject.Service.CategoryService;
import com.ecommerce.ecomProject.payload.CategoryResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/api/public/categories")
    public ResponseEntity<CategoryResponseDTO> getAllCategories(){
        return new ResponseEntity<>(categoryService.getAllCategories(),HttpStatus.OK);
    }

    @PostMapping("/api/public/add")
    public ResponseEntity<String> createCategory(@Valid @RequestBody Category category)
    {
        categoryService.createCategory(category);
        return new ResponseEntity<>("Category Added Successfully",HttpStatus.CREATED);
    }
    @DeleteMapping("/api/admin/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId)
    {
        categoryService.deleteCategory(categoryId);
        return new ResponseEntity<>("Category Deleted Successfully",HttpStatus.OK);
    }
    @PutMapping("/api/admin/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@Valid @RequestBody Category category, @PathVariable Long categoryId)
    {
        categoryService.updateCategory(category,categoryId);
        return new ResponseEntity<>("Updated..",HttpStatus.OK);
    }
}
