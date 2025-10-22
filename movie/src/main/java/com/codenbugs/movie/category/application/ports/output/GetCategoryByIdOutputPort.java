package com.codenbugs.movie.category.application.ports.output;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

import java.util.UUID;

public interface GetCategoryByIdOutputPort {
    CategoryDomainEntity findById(UUID id);
}
