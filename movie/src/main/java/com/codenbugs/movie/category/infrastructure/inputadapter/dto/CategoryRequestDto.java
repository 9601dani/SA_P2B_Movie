package com.codenbugs.movie.category.infrastructure.inputadapter.dto;

import com.codenbugs.movie.category.application.usecase.create.CreateCategoryDto;
import com.codenbugs.movie.category.application.usecase.update.UpdateCategoryDto;

public record CategoryRequestDto(
        String name
) {
    public CreateCategoryDto toDomain() {
        return new CreateCategoryDto(name);
    }

    public UpdateCategoryDto toUpdateDomain() {
        return new UpdateCategoryDto(name);
    }

}
