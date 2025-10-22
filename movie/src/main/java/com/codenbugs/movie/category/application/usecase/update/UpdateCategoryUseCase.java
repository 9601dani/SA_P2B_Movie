package com.codenbugs.movie.category.application.usecase.update;

import com.codenbugs.movie.category.application.ports.input.UpdateCategoryInputPort;
import com.codenbugs.movie.category.application.ports.output.UpdateCategoryOutputPort;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.common.application.annotations.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.UUID;
@UseCase
@RequiredArgsConstructor
public class UpdateCategoryUseCase implements UpdateCategoryInputPort {

    private final UpdateCategoryOutputPort updateCategoryOutputPort;

    @Override
    public CategoryDomainEntity update(UUID categoryId, UpdateCategoryDto categoryDto) {
        CategoryDomainEntity categoryToUpdate = categoryDto.toDomain();
        return updateCategoryOutputPort.update(categoryId, categoryToUpdate);
    }
}