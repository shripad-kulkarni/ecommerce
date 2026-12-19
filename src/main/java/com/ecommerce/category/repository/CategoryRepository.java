package com.ecommerce.category.repository;

import com.ecommerce.category.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findBySlug(String slug);

    Optional<Category> findByIdAndActiveTrue(Long id);

    Page<Category> findAllByActiveTrue(Pageable pageable);

    Page<Category> findAllByParentIdAndActiveTrue(Long parentId, Pageable pageable);

    boolean existsBySlug(String slug);

    boolean existsByParentId(Long parentId);
}
