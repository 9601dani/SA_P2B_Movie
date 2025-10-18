package com.codenbugs.movie.movie.application.usecase.findmovie;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.common.application.exception.EntityNotFount;
import com.codenbugs.movie.movie.application.factory.MovieCategoryFactory;
import com.codenbugs.movie.movie.application.ports.input.FindMovieByIdInputPort;
import com.codenbugs.movie.movie.application.ports.output.FindMovieByIdOutputPort;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindMovieByIdUseCase implements FindMovieByIdInputPort {

    private final FindMovieByIdOutputPort outputPort;
    private final MovieCategoryFactory factory;

    @Override
    public MovieDomainEntity findById(UUID id) {
        return outputPort.findById(id)
                .map(factory::createMovieWithCategories)
                .orElseThrow(() -> new EntityNotFount("Pelicula con Id " + id + " no encontrada"));
    }
}
