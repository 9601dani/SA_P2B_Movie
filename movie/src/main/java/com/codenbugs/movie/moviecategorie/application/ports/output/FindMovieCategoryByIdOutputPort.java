package com.codenbugs.movie.moviecategorie.application.ports.output;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindMovieCategoryByIdOutputPort {
    Optional<MovieCategoryDomainEntity> findById(UUID id);
}
