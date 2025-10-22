package com.codenbugs.movie.moviecategorie.application.useCase.update;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.util.UUID;

@Value
@AllArgsConstructor
public class UpdateMovieCategoryDto {
    UUID movieId;
    UUID categoryId;

    public MovieCategoryDomainEntity toDomain() {
        return new MovieCategoryDomainEntity(movieId, categoryId);
    }
}
