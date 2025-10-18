package com.codenbugs.movie.movie.application.ports.input;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

import java.util.List;

public interface ListAllMoviesActiveInputPort {
    List<MovieDomainEntity> findAllMoviesActive();
}
