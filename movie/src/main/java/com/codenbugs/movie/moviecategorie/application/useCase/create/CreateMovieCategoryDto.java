package com.codenbugs.movie.moviecategorie.application.useCase.create;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.util.UUID;

@Value
@AllArgsConstructor
public class CreateMovieCategoryDto {
    UUID movieId;
    UUID categoryId;

    public MovieCategoryDomainEntity toDomain() {
        return new MovieCategoryDomainEntity(movieId, categoryId);
    }
}
