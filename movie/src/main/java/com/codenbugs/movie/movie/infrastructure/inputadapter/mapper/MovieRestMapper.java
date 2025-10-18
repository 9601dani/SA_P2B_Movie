package com.codenbugs.movie.movie.infrastructure.inputadapter.mapper;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import com.codenbugs.movie.movie.infrastructure.inputadapter.dto.MovieResponseDto;
import org.springframework.stereotype.Component;

@Component
public class MovieRestMapper {

    public MovieResponseDto toMovieResponseDto(MovieDomainEntity domainEntity) {
        return MovieResponseDto.builder()
                .id(domainEntity.getId())
                .title(domainEntity.getTitle())
                .posterUrl(domainEntity.getPosterUrl())
                .synopsis(domainEntity.getSynopsis())
                .durationMinutes(domainEntity.getDurationMinutes())
                .director(domainEntity.getDirector())
                .classification(domainEntity.getClassification())
                .releaseDate(domainEntity.getReleaseDate())
                .active(domainEntity.isActive())
                .build();
    }
}
