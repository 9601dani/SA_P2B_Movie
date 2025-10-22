package com.codenbugs.movie.category.application.ports.input;

import com.codenbugs.movie.category.application.usecase.update.UpdateCategoryDto;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

import java.util.UUID;

public interface UpdateCategoryInputPort {
    CategoryDomainEntity update(UUID categoryId, UpdateCategoryDto categoryDto);
}
