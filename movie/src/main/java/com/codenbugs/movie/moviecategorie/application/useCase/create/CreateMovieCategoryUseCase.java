package com.codenbugs.movie.moviecategorie.application.useCase.create;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.moviecategorie.application.ports.input.CreateMovieCategoryInputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.SaveMovieCategoryOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class CreateMovieCategoryUseCase implements CreateMovieCategoryInputPort {

    private final SaveMovieCategoryOutputPort saveMovieCategoryOutputPort;

    @Override
    public MovieCategoryDomainEntity create(MovieCategoryDomainEntity d) {
        return saveMovieCategoryOutputPort.save(d);
    }
}
