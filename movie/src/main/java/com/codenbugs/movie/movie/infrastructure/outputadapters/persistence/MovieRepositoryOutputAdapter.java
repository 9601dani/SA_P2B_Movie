package com.codenbugs.movie.movie.infrastructure.outputadapters.persistence;

import com.codenbugs.movie.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.movie.movie.application.ports.output.FindMovieByIdOutputPort;
import com.codenbugs.movie.movie.application.ports.output.ListAllMoviesActiveOutputPort;
import com.codenbugs.movie.movie.application.ports.output.ListAllMoviesOutputPort;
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
        ListAllMoviesOutputPort {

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
}
