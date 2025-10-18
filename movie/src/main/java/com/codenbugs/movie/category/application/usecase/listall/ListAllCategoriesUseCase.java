package com.codenbugs.movie.category.application.usecase.listall;

import com.codenbugs.movie.category.application.ports.input.ListAllCategoriesInputPort;
import com.codenbugs.movie.category.application.ports.output.ListAllCategoriesOutputPort;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.common.application.annotations.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllCategoriesUseCase implements ListAllCategoriesInputPort {

    private final ListAllCategoriesOutputPort outputPort;

    @Override
    public List<CategoryDomainEntity> findAll() {
        return outputPort.findAll();
    }
}
