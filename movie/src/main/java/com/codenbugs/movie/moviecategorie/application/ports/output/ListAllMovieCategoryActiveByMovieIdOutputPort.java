package com.codenbugs.movie.moviecategorie.application.ports.output;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListAllMovieCategoryActiveByMovieIdOutputPort {
    List<MovieCategoryDomainEntity> listAllMovieCategoryActiveByMovieId(UUID movieId);
}
