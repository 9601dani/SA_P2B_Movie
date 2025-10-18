package com.codenbugs.movie.movie.infrastructure.inputadapter.dto;

import com.codenbugs.movie.movie.domain.model.MovieClassification;
import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
public record MovieResponseDto(
        UUID id,
        String title,
        String posterUrl,
        String synopsis,
        Integer durationMinutes,
        String director,
        MovieClassification classification,
        LocalDate releaseDate,
        boolean active
) {
}
