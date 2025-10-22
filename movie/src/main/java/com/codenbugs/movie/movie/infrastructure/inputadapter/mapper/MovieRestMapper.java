package com.codenbugs.movie.movie.infrastructure.inputadapter.mapper;

import com.codenbugs.movie.category.infrastructure.inputadapter.dto.CategoryResponseDto;
import com.codenbugs.movie.category.infrastructure.inputadapter.mapper.CategoryRestMapper;
import com.codenbugs.movie.movie.domain.model.MovieClassification;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import com.codenbugs.movie.movie.infrastructure.inputadapter.dto.MovieRequestDto;
import com.codenbugs.movie.movie.infrastructure.inputadapter.dto.MovieResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MovieRestMapper {

    private final CategoryRestMapper categoryRestMapper;

    public MovieResponseDto toMovieResponseDto(MovieDomainEntity domainEntity) {

        if (domainEntity == null) {
            return null;
        }

        List<CategoryResponseDto> categories = domainEntity.getCategories() != null
                ? domainEntity.getCategories().stream()
                    .map(categoryRestMapper::responseDto)
                    .toList()
                : List.of();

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
                .categories(categories)
                .build();
    }

}
