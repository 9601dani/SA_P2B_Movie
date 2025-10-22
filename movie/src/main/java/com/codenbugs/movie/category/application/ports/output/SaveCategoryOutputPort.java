package com.codenbugs.movie.category.application.ports.output;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

public interface SaveCategoryOutputPort {
    CategoryDomainEntity save(CategoryDomainEntity category);
}
