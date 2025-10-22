package com.codenbugs.movie.category.application.usecase.create;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class CreateCategoryDto {
    String name;

    public CategoryDomainEntity toDomain() {
        return new CategoryDomainEntity(null, name);
    }
}
