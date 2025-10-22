package com.codenbugs.movie.moviecategorie.application.useCase.delete;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.moviecategorie.application.ports.input.DeleteMovieCategoryInputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.DeleteMovieCategoryOutputPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class DeleteMovieCategoryUseCase implements DeleteMovieCategoryInputPort {

    private final DeleteMovieCategoryOutputPort deleteMovieCategoryOutputPort;

    @Override
    public void delete(java.util.UUID id) {
        deleteMovieCategoryOutputPort.deleteById(id);
    }
}
