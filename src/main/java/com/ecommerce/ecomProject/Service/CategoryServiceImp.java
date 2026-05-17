package com.ecommerce.ecomProject.Service;

import com.ecommerce.ecomProject.Model.Category;
import com.ecommerce.ecomProject.Repository.CategoryRepository;
import com.ecommerce.ecomProject.exceptions.ResourceNotFoundException;
import com.ecommerce.ecomProject.payload.CategoryDTO;
import com.ecommerce.ecomProject.payload.CategoryResponseDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImp implements CategoryService{


    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryResponseDTO getAllCategories() {

        List<Category> categories =  categoryRepository.findAll();
        List<CategoryDTO>categoryDTO = categories.stream()
                .map(c->modelMapper.map(c,CategoryDTO.class)).collect(Collectors.toList());

        CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();
        categoryResponseDTO.setContent(categoryDTO);

        return categoryResponseDTO;

    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        List<Category> categories = categoryRepository.findAll();
        Category category = categories.stream()
                .filter(n-> n.getCategoryId().equals(categoryId))
                .findFirst().orElseThrow(()->new ResourceNotFoundException(
                categoryId,
                "categoryId",
                "Category"));

        categoryRepository.delete(category);
    }

    @Override
    public Category updateCategory(Category category,Long categoryId) {
        List<Category> categories = categoryRepository.findAll();
        Optional<Category> existing = categories.stream().filter(c->c.getCategoryId().equals(categoryId))
                .findFirst();

        if(existing.isPresent())
        {
            Category existingCategory = existing.get();
            existingCategory.setCategoryName(category.getCategoryName());
            categoryRepository.save(existingCategory);
            return existingCategory;
        }
        else{
            throw new ResourceNotFoundException(
                    categoryId,
                    "categoryId",
                    "Category");
        }

    }
}
