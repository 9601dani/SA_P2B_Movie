package com.codenbugs.movie.movie.application.usecase.listallmovieactive;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.movie.application.factory.MovieCategoryFactory;
import com.codenbugs.movie.movie.application.ports.input.ListAllMoviesActiveInputPort;
import com.codenbugs.movie.movie.application.ports.output.ListAllMoviesActiveOutputPort;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllMoviesActiveUseCase implements ListAllMoviesActiveInputPort {

    private final ListAllMoviesActiveOutputPort findingAllMoviesActiveOutputPort;
    private final MovieCategoryFactory factory;

    @Override
    @Transactional(readOnly = true)
    public List<MovieDomainEntity> findAllMoviesActive() {
        return findingAllMoviesActiveOutputPort.findAllMoviesActive()
                .stream()
                .map(factory::createMovieWithCategories)
                .toList();
    }
}
