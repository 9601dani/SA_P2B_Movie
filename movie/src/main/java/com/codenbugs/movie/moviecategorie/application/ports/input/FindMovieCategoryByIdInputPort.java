package com.codenbugs.movie.moviecategorie.application.ports.input;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindMovieCategoryByIdInputPort {
    Optional<MovieCategoryDomainEntity> findById(UUID id);
}
