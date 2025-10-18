package com.codenbugs.movie.movie.domain.model;

import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.common.application.domain.annotations.DomainEntity;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;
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
    private List<CategoryDomainEntity> categories;

    public MovieDomainEntity(UUID id, String title, String posterUrl, String synopsis, Integer durationMinutes, String director, MovieClassification classification, LocalDate releaseDate, boolean active) {
        this.id = id;
        this.title = title;
        this.posterUrl = posterUrl;
        this.synopsis = synopsis;
        this.durationMinutes = durationMinutes;
        this.director = director;
        this.classification = classification;
        this.releaseDate = releaseDate;
        this.active = active;
    }

    public MovieDomainEntity(UUID id, String title, String posterUrl, String synopsis, Integer durationMinutes, String director, MovieClassification classification, LocalDate releaseDate, boolean active, List<CategoryDomainEntity> categories) {
        this.id = id;
        this.title = title;
        this.posterUrl = posterUrl;
        this.synopsis = synopsis;
        this.durationMinutes = durationMinutes;
        this.director = director;
        this.classification = classification;
        this.releaseDate = releaseDate;
        this.active = active;
        this.categories = categories;
    }
}
