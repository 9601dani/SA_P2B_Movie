package com.codenbugs.movie.moviecategorie.application.ports.input;

import com.codenbugs.movie.moviecategorie.application.useCase.update.UpdateMovieCategoryDto;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.UUID;

public interface UpdateMovieCategoryInputPort {
    MovieCategoryDomainEntity update(UUID id, UpdateMovieCategoryDto dto);
}
