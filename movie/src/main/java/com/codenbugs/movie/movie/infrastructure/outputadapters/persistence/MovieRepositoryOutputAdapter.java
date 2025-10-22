package com.codenbugs.movie.movie.infrastructure.outputadapters.persistence;

import com.codenbugs.movie.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.movie.movie.application.ports.output.*;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity.mapper.MovieRepositoryMapper;
import com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.repository.MovieDbEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class MovieRepositoryOutputAdapter implements ListAllMoviesActiveOutputPort, FindMovieByIdOutputPort,
        ListAllMoviesOutputPort, DeleteMovieOutputPort, SaveMovieOutputPort, UpdateMovieOutputPort {

    private final MovieDbEntityRepository movieDbEntityRepository;
    private final MovieRepositoryMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<MovieDomainEntity> findAllMoviesActive() {
        return movieDbEntityRepository.findAllByActiveTrueOrderByCreatedAtDesc()
                .stream()
                .map(mapper::toDomainEntity)
                .toList();
    }

    @Override
    public Optional<MovieDomainEntity> findById(UUID id) {
        return movieDbEntityRepository.findById(id)
                .map(mapper::toDomainEntity);
    }

    @Override
    public List<MovieDomainEntity> findAllMovies() {
        return movieDbEntityRepository.findAll()
                .stream()
                .map(mapper::toDomainEntity)
                .toList();
    }

    @Override
    public MovieDomainEntity save(MovieDomainEntity movie) {
        var db = movieDbEntityRepository.save(mapper.toDbEntity(movie));
        return mapper.toDomainEntity(db);
    }

    @Override
    public void deleteById(java.util.UUID id) {
        movieDbEntityRepository.deleteById(id);
    }

    @Override
    @Transactional
    public MovieDomainEntity update(UUID movieId, MovieDomainEntity movie) {
        var existingDbEntity = movieDbEntityRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found for update: " + movieId)); // Usa el ID de la ruta

        existingDbEntity.setTitle(movie.getTitle());
        existingDbEntity.setPosterUrl(movie.getPosterUrl());
        existingDbEntity.setSynopsis(movie.getSynopsis());
        existingDbEntity.setDurationMinutes(movie.getDurationMinutes());
        existingDbEntity.setDirector(movie.getDirector());
        existingDbEntity.setClassification(movie.getClassification());
        existingDbEntity.setReleaseDate(movie.getReleaseDate());
        existingDbEntity.setActive(movie.isActive());
        var updated = movieDbEntityRepository.save(existingDbEntity);

        return mapper.toDomainEntity(updated);
    }
}
