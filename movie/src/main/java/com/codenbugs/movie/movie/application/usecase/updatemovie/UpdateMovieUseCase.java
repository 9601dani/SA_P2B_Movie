package com.codenbugs.movie.movie.application.usecase.updatemovie;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.movie.application.ports.input.UpdateMovieInputPort;
import com.codenbugs.movie.movie.application.ports.output.UpdateMovieOutputPort;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class UpdateMovieUseCase implements UpdateMovieInputPort {

    private final UpdateMovieOutputPort updateMovieOutputPort;

    @Override
    public MovieDomainEntity update(UUID movieId, UpdateMovieDto movieDto) {
        MovieDomainEntity movieToUpdate = movieDto.toDomain();
        return updateMovieOutputPort.update(movieId, movieToUpdate);
    }
}
