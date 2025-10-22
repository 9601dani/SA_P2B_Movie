package com.codenbugs.movie.movie.application.usecase.createmovie;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.movie.application.ports.input.CreateMovieInputPort;
import com.codenbugs.movie.movie.application.ports.output.SaveMovieOutputPort;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class CreateMovieUseCase implements CreateMovieInputPort {

    private final SaveMovieOutputPort saveMovieOutputPort;

    @Override
    public MovieDomainEntity create(CreateMovieDto movieDto) {
        MovieDomainEntity movie = movieDto.toDomain();
        return saveMovieOutputPort.save(movie);
    }
}
