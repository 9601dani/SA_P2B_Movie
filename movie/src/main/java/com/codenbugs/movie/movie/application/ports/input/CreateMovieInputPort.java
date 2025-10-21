package com.codenbugs.movie.movie.application.ports.input;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

public interface CreateMovieInputPort {
    MovieDomainEntity create(MovieDomainEntity movie);
}
