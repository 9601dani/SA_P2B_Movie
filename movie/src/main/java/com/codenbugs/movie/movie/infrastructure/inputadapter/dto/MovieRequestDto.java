package com.codenbugs.movie.movie.infrastructure.inputadapter.dto;

import com.codenbugs.movie.movie.application.usecase.createmovie.CreateMovieDto;
import com.codenbugs.movie.movie.application.usecase.updatemovie.UpdateMovieDto;
import com.codenbugs.movie.movie.domain.model.MovieClassification;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record MovieRequestDto(
        String title,
        String posterUrl,
        String synopsis,
        Integer durationMinutes,
        String director,
        String classification,
        LocalDate releaseDate,
        Boolean active,
        List<UUID> categories
) {
    public CreateMovieDto toDomain() {
        MovieClassification movieClassification = classification != null ? MovieClassification.valueOf(classification) : null;
        return new CreateMovieDto(
                title, posterUrl, synopsis, durationMinutes, director,
                movieClassification, releaseDate, active != null ? active : true
        );
    }

    public UpdateMovieDto toUpdateDomain() {
        MovieClassification movieClassification = classification != null ? MovieClassification.valueOf(classification) : null;
        return new UpdateMovieDto(
                title, posterUrl, synopsis, durationMinutes, director,
                movieClassification, releaseDate, active != null ? active : true
        );
    }

}
