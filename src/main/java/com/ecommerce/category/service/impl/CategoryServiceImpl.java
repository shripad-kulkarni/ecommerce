package com.ecommerce.category.service.impl;

import com.ecommerce.category.dto.request.CreateCategoryRequest;
import com.ecommerce.category.dto.request.UpdateCategoryRequest;
import com.ecommerce.category.dto.request.UpdateCategoryStatusRequest;
import com.ecommerce.category.dto.response.CategoryResponse;
import com.ecommerce.category.entity.Category;
import com.ecommerce.category.mapper.CategoryMapper;
import com.ecommerce.category.repository.CategoryRepository;
import com.ecommerce.category.service.CategoryService;
import com.ecommerce.common.exception.BadRequestException;
import com.ecommerce.common.exception.ConflictException;
import com.ecommerce.common.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

@Service
public class CategoryServiceImpl implements CategoryService {

    private static final Pattern NON_ALPHANUMERIC = Pattern.compile("[^a-z0-9]+");

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryResponse> getActiveCategories(Pageable pageable) {
        return categoryRepository.findAllByActiveTrue(pageable).map(categoryMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryResponse> getActiveChildren(Long parentId, Pageable pageable) {
        getActiveCategoryById(parentId);
        return categoryRepository.findAllByParentIdAndActiveTrue(parentId, pageable)
                .map(categoryMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getActiveCategoryById(Long id) {
        Category category = categoryRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return categoryMapper.toResponse(category);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getActiveCategoryBySlug(String slug) {
        Category category = categoryRepository.findBySlug(normalizeSlug(slug))
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        if (!category.isActive()) {
            throw new ResourceNotFoundException("Category not found");
        }
        return categoryMapper.toResponse(category);
    }

    @Override
    @Transactional
    public CategoryResponse createCategory(CreateCategoryRequest request) {
        validateParent(request.parentId(), null);

        String slug = generateSlug(request.name());
        if (categoryRepository.existsBySlug(slug)) {
            throw new ConflictException("Category slug already exists");
        }
        Category category = new Category(
                request.name().trim(),
                slug,
                normalizeOptional(request.description()),
                normalizeOptional(request.imageUrl()),
                request.parentId()
        );
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long id, UpdateCategoryRequest request) {
        Category category = getCategoryById(id);
        validateParent(request.parentId(), id);

        String slug = generateSlug(request.name());
        if (!slug.equals(category.getSlug())) {
            java.util.Optional<Category> existing = categoryRepository.findBySlug(slug);
            if (existing.isPresent() && !existing.get().getId().equals(id)) {
                throw new ConflictException("Category slug already exists");
            }
        }

        category.update(
                request.name().trim(),
                slug,
                normalizeOptional(request.description()),
                normalizeOptional(request.imageUrl()),
                request.parentId()
        );
        return categoryMapper.toResponse(category);
    }

    @Override
    @Transactional
    public CategoryResponse updateCategoryStatus(Long id, UpdateCategoryStatusRequest request) {
        Category category = getCategoryById(id);
        category.setActive(request.active());
        return categoryMapper.toResponse(category);
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        if (categoryRepository.existsByParentId(id)) {
            throw new ConflictException("Category cannot be deleted because it has child categories");
        }
        categoryRepository.delete(category);
    }

    private Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    private void validateParent(Long parentId, Long categoryId) {
        if (parentId == null) {
            return;
        }
        if (categoryId != null && parentId.equals(categoryId)) {
            throw new BadRequestException("A category cannot be its own parent");
        }

        Category parent = categoryRepository.findById(parentId)
                .orElseThrow(() -> new BadRequestException("Invalid parent category"));
        if (!parent.isActive()) {
            throw new ConflictException("Parent category is inactive");
        }

        Long currentId = parent.getParentId();
        while (currentId != null) {
            if (categoryId != null && currentId.equals(categoryId)) {
                throw new BadRequestException("Category hierarchy cycle is not allowed");
            }
            parent = categoryRepository.findById(currentId)
                    .orElseThrow(() -> new BadRequestException("Invalid category hierarchy"));
            currentId = parent.getParentId();
        }
    }

    private String generateSlug(String name) {
        String normalized = Normalizer.normalize(name.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT);
        String slug = NON_ALPHANUMERIC.matcher(normalized).replaceAll("-").replaceAll("^-|-$", "");
        if (slug.isEmpty()) {
            throw new BadRequestException("Category name does not produce a valid slug");
        }
        return slug;
    }

    private String normalizeSlug(String slug) {
        return generateSlug(slug);
    }

    private String normalizeOptional(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
