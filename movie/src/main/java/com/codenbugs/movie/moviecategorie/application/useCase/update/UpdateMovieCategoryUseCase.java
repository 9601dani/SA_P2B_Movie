package com.codenbugs.movie.moviecategorie.application.useCase.update;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.moviecategorie.application.ports.input.UpdateMovieCategoryInputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.UpdateMovieCategoryOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UpdateMovieCategoryUseCase implements UpdateMovieCategoryInputPort {

    private final UpdateMovieCategoryOutputPort updateMovieCategoryOutputPort;

    @Override
    public MovieCategoryDomainEntity update(MovieCategoryDomainEntity d) {
        return updateMovieCategoryOutputPort.update(d);
    }
}
