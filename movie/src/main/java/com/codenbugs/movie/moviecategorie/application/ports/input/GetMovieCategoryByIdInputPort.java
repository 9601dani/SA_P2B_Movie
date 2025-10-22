package com.codenbugs.movie.moviecategorie.application.ports.input;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.UUID;

public interface GetMovieCategoryByIdInputPort {
    MovieCategoryDomainEntity getById(UUID id);
}
