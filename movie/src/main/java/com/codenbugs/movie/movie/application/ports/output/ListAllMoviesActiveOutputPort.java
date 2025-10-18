package com.codenbugs.movie.movie.application.ports.output;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

import java.util.List;

public interface ListAllMoviesActiveOutputPort {
    List<MovieDomainEntity> findAllMoviesActive();
}
