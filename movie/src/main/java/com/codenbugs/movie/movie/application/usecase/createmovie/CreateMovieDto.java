package com.codenbugs.movie.movie.application.usecase.createmovie;

import com.codenbugs.movie.movie.domain.model.MovieClassification;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Value
@AllArgsConstructor
public class CreateMovieDto {
    String title;
    String posterUrl;
    String synopsis;
    Integer durationMinutes;
    String director;
    MovieClassification classification;
    LocalDate releaseDate;
    boolean active;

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
