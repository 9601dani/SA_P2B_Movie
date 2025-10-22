package com.codenbugs.movie.moviecategorie.application.ports.output;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

public interface SaveMovieCategoryOutputPort {
    MovieCategoryDomainEntity save(MovieCategoryDomainEntity d);
}
