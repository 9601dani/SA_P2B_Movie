package com.codenbugs.movie.movie.infrastructure.inputadapter.mapper;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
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


    public MovieDomainEntity toMovieDomain(MovieRequestDto req) {

        MovieClassification classification = null;
        if (req.classification() != null) {
            classification = MovieClassification.valueOf(req.classification());
        }

        // Usamos el constructor de 9 argumentos del MovieDomainEntity
        return new MovieDomainEntity(
                null,
                req.title(),
                req.posterUrl(),
                req.synopsis(),
                req.durationMinutes(),
                req.director(),
                classification,
                req.releaseDate(),
                req.active() != null ? req.active() : true
        );
    }

    public MovieDomainEntity toMovieDomainWithId(UUID id, MovieRequestDto req) {
        MovieClassification classification = req.classification() != null
                ? MovieClassification.valueOf(req.classification())
                : null;

        return new MovieDomainEntity(
                null,
                req.title(),
                req.posterUrl(),
                req.synopsis(),
                req.durationMinutes(),
                req.director(),
                classification,
                req.releaseDate(),
                req.active() != null ? req.active() : true
        );
    }
}
