package com.codenbugs.movie.moviecategorie.application.ports.output;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

public interface UpdateMovieCategoryOutputPort {
    MovieCategoryDomainEntity update(MovieCategoryDomainEntity d);
}
