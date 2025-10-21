package com.codenbugs.movie.movie.application.ports.input;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

public interface UpdateMovieInputPort {
    MovieDomainEntity update(MovieDomainEntity movie);
}
