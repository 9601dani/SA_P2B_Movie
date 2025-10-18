package com.codenbugs.movie.category.infrastructure.outputadapters.persistence;

import com.codenbugs.movie.category.application.ports.output.ListAllCategoriesByMovieIdOutputPort;
import com.codenbugs.movie.category.application.ports.output.ListAllCategoriesOutputPort;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.category.infrastructure.outputadapters.persistence.entity.mapper.CategoryRepositoryMapper;
import com.codenbugs.movie.category.infrastructure.outputadapters.persistence.repository.CategoryDbEntityJpaRepository;
import com.codenbugs.movie.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.movie.moviecategorie.application.ports.output.ListAllMovieCategoryActiveByMovieIdOutputPort;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class CategoryRepositoryOutputAdapter implements ListAllCategoriesByMovieIdOutputPort, ListAllCategoriesOutputPort {

    private final CategoryRepositoryMapper mapper;
    private final CategoryDbEntityJpaRepository categoryDbEntityJpaRepository;
    private final ListAllMovieCategoryActiveByMovieIdOutputPort listAllMovieCategoryActiveByMovieIdOutputPort;

    @Override
    public List<CategoryDomainEntity> findAllByMovieId(UUID movieId) {
        List<MovieCategoryDomainEntity> moviesIds = listAllMovieCategoryActiveByMovieIdOutputPort.listAllMovieCategoryActiveByMovieId(movieId);
        List<UUID> categoryIds = moviesIds.stream().map(MovieCategoryDomainEntity::getCategoryId).toList();

        return categoryDbEntityJpaRepository.findAllByIdIn(categoryIds)
                .stream()
                .map(mapper::toDomainEntity)
                .toList();
    }

    @Override
    public List<CategoryDomainEntity> findAll() {
        return categoryDbEntityJpaRepository.findAll()
                .stream()
                .map(mapper::toDomainEntity)
                .toList();
    }
}
