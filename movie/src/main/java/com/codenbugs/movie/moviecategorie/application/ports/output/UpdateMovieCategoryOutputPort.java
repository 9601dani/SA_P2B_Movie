package com.codenbugs.movie.moviecategorie.application.ports.output;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.UUID;

public interface UpdateMovieCategoryOutputPort {
    MovieCategoryDomainEntity update(UUID id, MovieCategoryDomainEntity d);
}
