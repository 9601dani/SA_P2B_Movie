package com.codenbugs.movie.moviecategorie.domain.model;

import com.codenbugs.movie.common.application.domain.annotations.DomainEntity;
import lombok.Getter;

import java.util.UUID;

@DomainEntity
@Getter
public class MovieCategoryDomainEntity {
    private UUID id;
    private final UUID movieId;
    private final UUID categoryId;

    public MovieCategoryDomainEntity(UUID id, UUID movieId, UUID categoryId) {
        this.id = id;
        this.movieId = movieId;
        this.categoryId = categoryId;
    }

    public MovieCategoryDomainEntity(UUID movieId, UUID categoryId) {
        this.movieId = movieId;
        this.categoryId = categoryId;
    }
}
