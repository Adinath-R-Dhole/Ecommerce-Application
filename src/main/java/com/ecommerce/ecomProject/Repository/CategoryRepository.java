package com.ecommerce.ecomProject.Repository;

import com.ecommerce.ecomProject.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
