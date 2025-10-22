package com.codenbugs.movie.moviecategorie.application.ports.input;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

public interface CreateMovieCategoryInputPort {
    MovieCategoryDomainEntity create(MovieCategoryDomainEntity d);
}
