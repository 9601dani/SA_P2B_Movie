package com.codenbugs.movie.moviecategorie.application.ports.input;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

public interface UpdateMovieCategoryInputPort {
    MovieCategoryDomainEntity update(MovieCategoryDomainEntity d);
}
