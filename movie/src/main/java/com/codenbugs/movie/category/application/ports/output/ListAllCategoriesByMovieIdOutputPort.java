package com.codenbugs.movie.category.application.ports.output;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListAllCategoriesByMovieIdOutputPort {
    List<CategoryDomainEntity> findAllByMovieId(UUID movieId);
}
