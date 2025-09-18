package dmt.bt07.repository;

import dmt.bt07.entity.CategoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
    Page<CategoryEntity> findByNameContaining(String keyword, Pageable pageable);
    Page<CategoryEntity> findByNameContainingIgnoreCase(String name, Pageable pageable);

}
