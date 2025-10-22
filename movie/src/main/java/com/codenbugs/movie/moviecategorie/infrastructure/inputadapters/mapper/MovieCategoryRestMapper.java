package com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.mapper;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.dto.MovieCategoryRequestDto;
import com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.dto.MovieCategoryResponseDto;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class MovieCategoryRestMapper {
    public MovieCategoryResponseDto toResponseDto(MovieCategoryDomainEntity entity) {
        if (entity == null) return null;

        return MovieCategoryResponseDto.builder()
                .id(entity.getId())
                .movieId(entity.getMovieId())
                .categoryId(entity.getCategoryId())
                .build();
    }
}
