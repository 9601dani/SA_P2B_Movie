package com.codenbugs.movie.moviecategorie.application.useCase.update;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.moviecategorie.application.ports.input.UpdateMovieCategoryInputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.UpdateMovieCategoryOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class UpdateMovieCategoryUseCase implements UpdateMovieCategoryInputPort {

    private final UpdateMovieCategoryOutputPort updateMovieCategoryOutputPort;

    @Override
    @Transactional
    public MovieCategoryDomainEntity update(UUID id, UpdateMovieCategoryDto dto) {
        MovieCategoryDomainEntity domain = dto.toDomain();
        return updateMovieCategoryOutputPort.update(id, domain);
    }
}
