package com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.dto;

import com.codenbugs.movie.moviecategorie.application.useCase.create.CreateMovieCategoryDto;
import com.codenbugs.movie.moviecategorie.application.useCase.update.UpdateMovieCategoryDto;

import java.util.UUID;

public record MovieCategoryRequestDto(
        UUID movieId,
        UUID categoryId
) {
    public CreateMovieCategoryDto toDomain() {
        return new CreateMovieCategoryDto(movieId, categoryId);
    }

    public UpdateMovieCategoryDto toUpdateDomain() {
        return new UpdateMovieCategoryDto(movieId, categoryId);
    }
}
