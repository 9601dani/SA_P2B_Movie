package com.codenbugs.movie.category.application.usecase.update;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class UpdateCategoryDto {
    String name;

    public CategoryDomainEntity toDomain() {
        return new CategoryDomainEntity(null, name);
    }
}
