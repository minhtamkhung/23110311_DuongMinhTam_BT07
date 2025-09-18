package dmt.bt07.service.impl;

import dmt.bt07.entity.CategoryEntity;
import dmt.bt07.repository.CategoryRepository;
import dmt.bt07.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Page<CategoryEntity> getAll(Pageable pageable, String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return categoryRepository.findByNameContaining(keyword, pageable);
        }
        return categoryRepository.findAll(pageable);
    }

    @Override
    public CategoryEntity getById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public CategoryEntity save(CategoryEntity category) {
        return categoryRepository.save(category);
    }

    @Override
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
}
