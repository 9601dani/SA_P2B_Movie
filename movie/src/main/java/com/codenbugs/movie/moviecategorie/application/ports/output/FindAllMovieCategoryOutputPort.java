package com.codenbugs.movie.moviecategorie.application.ports.output;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.List;

public interface FindAllMovieCategoryOutputPort {
    List<MovieCategoryDomainEntity> findAll();
}
