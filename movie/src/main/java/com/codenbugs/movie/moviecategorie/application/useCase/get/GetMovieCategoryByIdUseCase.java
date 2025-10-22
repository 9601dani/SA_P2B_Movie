package com.codenbugs.movie.moviecategorie.application.useCase.get;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.moviecategorie.application.ports.input.GetMovieCategoryByIdInputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.FindMovieCategoryByIdOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class GetMovieCategoryByIdUseCase implements GetMovieCategoryByIdInputPort {

    private final FindMovieCategoryByIdOutputPort findMovieCategoryByIdOutputPort;

    @Override
    public MovieCategoryDomainEntity getById(UUID id) {
        return findMovieCategoryByIdOutputPort.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }
}
