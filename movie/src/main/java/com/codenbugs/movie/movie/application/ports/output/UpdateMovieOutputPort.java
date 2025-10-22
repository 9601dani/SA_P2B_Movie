package com.codenbugs.movie.movie.application.ports.output;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

import java.util.UUID;

public interface UpdateMovieOutputPort {
    MovieDomainEntity update(UUID movieId, MovieDomainEntity movie);
}
