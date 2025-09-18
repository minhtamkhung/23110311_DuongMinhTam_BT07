package dmt.bt07.service;

import dmt.bt07.entity.CategoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<CategoryEntity> getAll(Pageable pageable, String keyword);
    CategoryEntity getById(Long id);
    CategoryEntity save(CategoryEntity category);
    void delete(Long id);
}
