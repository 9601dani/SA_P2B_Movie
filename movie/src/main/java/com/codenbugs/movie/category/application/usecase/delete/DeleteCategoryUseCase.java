package com.codenbugs.movie.category.application.usecase.delete;

import com.codenbugs.movie.category.application.ports.input.DeleteCategoryInputPort;
import com.codenbugs.movie.category.application.ports.output.DeleteCategoryOutputPort;
import com.codenbugs.movie.common.application.annotations.UseCase;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class DeleteCategoryUseCase implements DeleteCategoryInputPort {

    private final DeleteCategoryOutputPort deleteCategoryOutputPort;

    @Override
    public void delete(java.util.UUID id) {
        deleteCategoryOutputPort.deleteById(id);
    }
}
