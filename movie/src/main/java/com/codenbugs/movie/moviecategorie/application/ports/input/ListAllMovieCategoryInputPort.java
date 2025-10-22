package com.codenbugs.movie.moviecategorie.application.ports.input;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.List;

public interface ListAllMovieCategoryInputPort {
    List<MovieCategoryDomainEntity> listAll();
}
