package com.codenbugs.movie.movie.application.ports.output;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindMovieByIdOutputPort {
    Optional<MovieDomainEntity> findById(UUID id);

}
