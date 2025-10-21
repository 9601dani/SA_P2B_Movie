package com.codenbugs.movie.movie.application.ports.output;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

public interface SaveMovieOutputPort {
    MovieDomainEntity save(MovieDomainEntity movie);
}
