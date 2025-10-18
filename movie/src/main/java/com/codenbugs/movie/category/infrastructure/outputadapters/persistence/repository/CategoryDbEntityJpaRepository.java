package com.codenbugs.movie.category.infrastructure.outputadapters.persistence.repository;

import com.codenbugs.movie.category.infrastructure.outputadapters.persistence.entity.CategoryDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CategoryDbEntityJpaRepository extends JpaRepository<CategoryDbEntity, UUID> {
    List<CategoryDbEntity> findAllByIdIn(List<UUID> ids);
}
