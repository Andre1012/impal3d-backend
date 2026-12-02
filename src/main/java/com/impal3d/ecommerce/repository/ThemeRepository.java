package com.impal3d.ecommerce.repository;

import com.impal3d.ecommerce.model.Theme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ThemeRepository extends JpaRepository<Theme, Integer> {
    boolean existsBySlug(String slug);
}
