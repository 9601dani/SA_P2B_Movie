package com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence;

import com.codenbugs.movie.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.movie.movie.application.ports.output.FindMovieByIdOutputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.*;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.entity.MovieCategoryDbEntity;
import com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.entity.mapper.MovieCategoryRepositoryMapper;
import com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.repository.MovieCategoryDBRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class MovieCategoryRepositoryOutputAdapter implements ListAllMovieCategoryActiveByMovieIdOutputPort, SaveMovieCategoryOutputPort,
        UpdateMovieCategoryOutputPort, FindAllMovieCategoryOutputPort,
        FindMovieCategoryByIdOutputPort, DeleteMovieCategoryOutputPort
{

    private final MovieCategoryDBRepository movieCategoryDBRepository;
    private final MovieCategoryRepositoryMapper movieCategoryRepositoryMapper;

    @Override
    public List<MovieCategoryDomainEntity> listAllMovieCategoryActiveByMovieId(UUID movieId) {
        return movieCategoryDBRepository.findAllByMovieId(movieId)
                .stream()
                .map(movieCategoryRepositoryMapper::toDomainEntity)
                .toList();
    }
    @Override
    public MovieCategoryDomainEntity save(MovieCategoryDomainEntity d) {
        MovieCategoryDbEntity entity = movieCategoryRepositoryMapper.toDbEntity(d);
        MovieCategoryDbEntity saved = movieCategoryDBRepository.save(entity);
        return movieCategoryRepositoryMapper.toDomainEntity(saved);
    }

    @Override
    public MovieCategoryDomainEntity update(MovieCategoryDomainEntity d) {
        MovieCategoryDbEntity entity = movieCategoryRepositoryMapper.toDbEntity(d);
        MovieCategoryDbEntity updated = movieCategoryDBRepository.save(entity);
        return movieCategoryRepositoryMapper.toDomainEntity(updated);
    }

    @Override
    public List<MovieCategoryDomainEntity> findAll() {
        return movieCategoryDBRepository.findAll().stream()
                .map(movieCategoryRepositoryMapper::toDomainEntity)
                .toList();
    }

    @Override
    public Optional<MovieCategoryDomainEntity> findById(UUID id) {
        return movieCategoryDBRepository.findById(id).map(movieCategoryRepositoryMapper::toDomainEntity);
    }

    @Override
    public void deleteById(UUID id) {
        movieCategoryDBRepository.deleteById(id);
    }
}
