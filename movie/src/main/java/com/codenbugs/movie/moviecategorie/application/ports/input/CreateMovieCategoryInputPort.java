package com.codenbugs.movie.moviecategorie.application.ports.input;

import com.codenbugs.movie.moviecategorie.application.useCase.create.CreateMovieCategoryDto;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

public interface CreateMovieCategoryInputPort {
    MovieCategoryDomainEntity create(CreateMovieCategoryDto dto);
}
