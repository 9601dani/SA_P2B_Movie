package com.codenbugs.movie.moviecategorie.application.useCase.listall;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.moviecategorie.application.ports.input.ListAllMovieCategoryInputPort;
import com.codenbugs.movie.moviecategorie.application.ports.output.FindAllMovieCategoryOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllMovieCategoryUseCase implements ListAllMovieCategoryInputPort {

    private final FindAllMovieCategoryOutputPort findAllMovieCategoryOutputPort;

    @Override
    public List<MovieCategoryDomainEntity> listAll() {
        return findAllMovieCategoryOutputPort.findAll();
    }
}
