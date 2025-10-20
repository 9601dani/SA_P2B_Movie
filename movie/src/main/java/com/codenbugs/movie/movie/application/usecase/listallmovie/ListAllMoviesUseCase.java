package com.codenbugs.movie.movie.application.usecase.listallmovie;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.movie.application.factory.MovieCategoryFactory;
import com.codenbugs.movie.movie.application.ports.input.ListAllMoviesInputPort;
import com.codenbugs.movie.movie.application.ports.output.ListAllMoviesOutputPort;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllMoviesUseCase implements ListAllMoviesInputPort {

    private final MovieCategoryFactory factory;
    private final ListAllMoviesOutputPort listAllMoviesOutputPort;


    @Override
    @Transactional(readOnly = true)
    public List<MovieDomainEntity> findAllMovies() {
        return listAllMoviesOutputPort.findAllMovies()
                .stream()
                .map(factory::createMovieWithCategories)
                .toList();
    }
}
