package com.codenbugs.movie.category.application.ports.input;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

import java.util.List;

public interface ListAllCategoriesInputPort {
    List<CategoryDomainEntity> findAll();
}
