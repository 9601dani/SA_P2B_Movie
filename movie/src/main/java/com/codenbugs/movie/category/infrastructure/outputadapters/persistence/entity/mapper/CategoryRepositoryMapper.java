package com.codenbugs.movie.category.infrastructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.category.infrastructure.outputadapters.persistence.entity.CategoryDbEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryRepositoryMapper {
    public CategoryDbEntity toDbEntity(CategoryDomainEntity categoryDomainEntity) {
        if (categoryDomainEntity == null) {
            return null;
        }
        return CategoryDbEntity.builder()
                .id(categoryDomainEntity.getId())
                .name(categoryDomainEntity.getName())
                .build();
    }


    public CategoryDomainEntity toDomainEntity(CategoryDbEntity categoryDbEntity) {
        if (categoryDbEntity == null) {
            return null;
        }

        return new CategoryDomainEntity(categoryDbEntity.getId(), categoryDbEntity.getName());
    }
}
