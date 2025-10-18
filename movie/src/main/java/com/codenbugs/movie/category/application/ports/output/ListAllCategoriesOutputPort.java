package com.codenbugs.movie.category.application.ports.output;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

import java.util.List;

public interface ListAllCategoriesOutputPort {
    List<CategoryDomainEntity> findAll();
}
