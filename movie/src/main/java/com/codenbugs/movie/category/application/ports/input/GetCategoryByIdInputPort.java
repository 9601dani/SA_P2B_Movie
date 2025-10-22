package com.codenbugs.movie.category.application.ports.input;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

import java.util.UUID;

public interface GetCategoryByIdInputPort {
    CategoryDomainEntity findById(UUID id);
}
