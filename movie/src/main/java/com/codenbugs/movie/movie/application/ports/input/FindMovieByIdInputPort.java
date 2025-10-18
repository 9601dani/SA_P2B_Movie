package com.codenbugs.movie.movie.application.ports.input;


import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

import java.util.UUID;

public interface FindMovieByIdInputPort {
    MovieDomainEntity findById(UUID id);
}
