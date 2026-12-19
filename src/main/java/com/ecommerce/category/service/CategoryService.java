package com.ecommerce.category.service;

import com.ecommerce.category.dto.request.CreateCategoryRequest;
import com.ecommerce.category.dto.request.UpdateCategoryRequest;
import com.ecommerce.category.dto.request.UpdateCategoryStatusRequest;
import com.ecommerce.category.dto.response.CategoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {

    Page<CategoryResponse> getActiveCategories(Pageable pageable);

    Page<CategoryResponse> getActiveChildren(Long parentId, Pageable pageable);

    CategoryResponse getActiveCategoryById(Long id);

    CategoryResponse getActiveCategoryBySlug(String slug);

    CategoryResponse createCategory(CreateCategoryRequest request);

    CategoryResponse updateCategory(Long id, UpdateCategoryRequest request);

    CategoryResponse updateCategoryStatus(Long id, UpdateCategoryStatusRequest request);

    void deleteCategory(Long id);
}
