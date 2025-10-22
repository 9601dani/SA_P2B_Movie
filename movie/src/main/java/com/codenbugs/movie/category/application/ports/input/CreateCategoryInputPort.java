package com.codenbugs.movie.category.application.ports.input;

import com.codenbugs.movie.category.application.usecase.create.CreateCategoryDto;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

public interface CreateCategoryInputPort {
    CategoryDomainEntity create(CreateCategoryDto categoryDto);
}
