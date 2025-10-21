package com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity.MovieDbEntity;
import org.springframework.stereotype.Component;

@Component
public class MovieRepositoryMapper {

    public MovieDomainEntity toDomainEntity(MovieDbEntity movieDbEntity) {
        if (movieDbEntity == null) {
            return null;
        }
        return new MovieDomainEntity(movieDbEntity.getId(),
                movieDbEntity.getTitle(),
                movieDbEntity.getPosterUrl(),
                movieDbEntity.getSynopsis(),
                movieDbEntity.getDurationMinutes(),
                movieDbEntity.getDirector(),
                movieDbEntity.getClassification(),
                movieDbEntity.getReleaseDate(),
                movieDbEntity.isActive());
    }
    public MovieDbEntity toDbEntity(MovieDomainEntity movieDomainEntity) {
        if (movieDomainEntity == null) {
            throw new IllegalArgumentException("Cannot map null MovieDomainEntity to MovieDbEntity for persistence.");
        }

        return MovieDbEntity.builder()
                .id(movieDomainEntity.getId())
                .title(movieDomainEntity.getTitle())
                .posterUrl(movieDomainEntity.getPosterUrl())
                .synopsis(movieDomainEntity.getSynopsis())
                .durationMinutes(movieDomainEntity.getDurationMinutes())
                .director(movieDomainEntity.getDirector())
                .classification(movieDomainEntity.getClassification())
                .releaseDate(movieDomainEntity.getReleaseDate())
                .active(movieDomainEntity.isActive())
                .build();
    }
}
