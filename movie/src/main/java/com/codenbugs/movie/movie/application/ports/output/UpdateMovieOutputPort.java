package com.codenbugs.movie.movie.application.ports.output;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

public interface UpdateMovieOutputPort {
    MovieDomainEntity update(MovieDomainEntity movie);
}
