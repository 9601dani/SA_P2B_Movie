package com.codenbugs.movie.moviecategorie.application.useCase.create;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.moviecategorie.application.ports.input.CreateMovieCategoryInputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.SaveMovieCategoryOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class CreateMovieCategoryUseCase implements CreateMovieCategoryInputPort {

    private final SaveMovieCategoryOutputPort saveMovieCategoryOutputPort;

    @Override
    @Transactional
    public MovieCategoryDomainEntity create(CreateMovieCategoryDto dto) {
        MovieCategoryDomainEntity domain = dto.toDomain();
        return saveMovieCategoryOutputPort.save(domain);
    }
}
