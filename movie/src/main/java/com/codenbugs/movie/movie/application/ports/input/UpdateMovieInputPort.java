package com.codenbugs.movie.movie.application.ports.input;

import com.codenbugs.movie.movie.application.usecase.updatemovie.UpdateMovieDto;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;

import java.util.UUID;

public interface UpdateMovieInputPort {
    MovieDomainEntity update(UUID movieId, UpdateMovieDto movieDto);
}
