package com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence;

import com.codenbugs.movie.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.movie.moviecategorie.application.ports.output.ListAllMovieCategoryActiveByMovieIdOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.entity.mapper.MovieCategoryRepositoryMapper;
import com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.repository.MovieCategoryDBRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class MovieCategoryRepositoryOutputAdapter implements ListAllMovieCategoryActiveByMovieIdOutputPort {

    private final MovieCategoryDBRepository movieCategoryDBRepository;
    private final MovieCategoryRepositoryMapper movieCategoryRepositoryMapper;

    @Override
    public List<MovieCategoryDomainEntity> listAllMovieCategoryActiveByMovieId(UUID movieId) {
        return movieCategoryDBRepository.findAllByMovieId(movieId)
                .stream()
                .map(movieCategoryRepositoryMapper::toDomainEntity)
                .toList();
    }
}
