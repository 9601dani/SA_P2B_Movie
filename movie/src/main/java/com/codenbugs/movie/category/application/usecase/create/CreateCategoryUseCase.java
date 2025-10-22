package com.codenbugs.movie.category.application.usecase.create;

import com.codenbugs.movie.category.application.ports.input.CreateCategoryInputPort;
import com.codenbugs.movie.category.application.ports.output.SaveCategoryOutputPort;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.common.application.annotations.UseCase;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class CreateCategoryUseCase implements CreateCategoryInputPort {

    private final SaveCategoryOutputPort saveCategoryOutputPort;

    @Override
    public CategoryDomainEntity create(CreateCategoryDto categoryDto) {
        CategoryDomainEntity category = categoryDto.toDomain();
        return saveCategoryOutputPort.save(category);
    }
}
