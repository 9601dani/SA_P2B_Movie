package com.codenbugs.movie.movie.application.usecase.updatemovie;

import com.codenbugs.movie.movie.domain.model.MovieClassification;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.time.LocalDate;

public class UpdateMovieDto {
    String title;
    String posterUrl;
    String synopsis;
    Integer durationMinutes;
    String director;
    MovieClassification classification;
    LocalDate releaseDate;
    boolean active;

    public UpdateMovieDto(String title, String posterUrl, String synopsis, Integer durationMinutes, String director, MovieClassification movieClassification, LocalDate releaseDate, boolean b) {
    }

    public MovieDomainEntity toDomain(){
        return new MovieDomainEntity(
                null,
                title,
                posterUrl,
                synopsis,
                durationMinutes,
                director,
                classification,
                releaseDate,
                active
        );
    }
}
