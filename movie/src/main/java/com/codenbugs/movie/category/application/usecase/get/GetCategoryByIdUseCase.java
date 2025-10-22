package com.codenbugs.movie.category.application.usecase.get;

import com.codenbugs.movie.category.application.ports.input.GetCategoryByIdInputPort;
import com.codenbugs.movie.category.application.ports.output.GetCategoryByIdOutputPort;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.common.application.annotations.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class GetCategoryByIdUseCase implements GetCategoryByIdInputPort {

    private final GetCategoryByIdOutputPort getCategoryByIdOutputPort;

    @Override
    public CategoryDomainEntity findById(UUID id) {
        return getCategoryByIdOutputPort.findById(id);
    }
}
