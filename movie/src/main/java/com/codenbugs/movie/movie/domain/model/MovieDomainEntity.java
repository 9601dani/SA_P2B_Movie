package com.codenbugs.movie.movie.domain.model;

import com.codenbugs.movie.common.application.domain.annotations.DomainEntity;
import lombok.Getter;

import java.time.LocalDate;
import java.util.UUID;

@DomainEntity
@Getter
public class MovieDomainEntity {
    private UUID id;
    private String title;
    private String posterUrl;
    private String synopsis;
    private Integer durationMinutes;
    private String director;
    private MovieClassification classification;
    private LocalDate releaseDate;
    private boolean active;
}
