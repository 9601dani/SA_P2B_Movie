package com.codenbugs.movie.category.application.ports.input;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

public interface CreateCategoryInputPort {
    CategoryDomainEntity create(CategoryDomainEntity category);
}
