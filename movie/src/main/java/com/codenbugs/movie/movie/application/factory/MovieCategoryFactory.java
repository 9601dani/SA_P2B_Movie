package com.codenbugs.movie.movie.application.factory;

import com.codenbugs.movie.category.application.ports.output.ListAllCategoriesByMovieIdOutputPort;
import com.codenbugs.movie.category.domain.model.CategoryDomainEntity;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MovieCategoryFactory {

    private final ListAllCategoriesByMovieIdOutputPort listAllMovieCategoryActiveByMovieIdOutputPort;

    public MovieDomainEntity createMovieWithCategories(MovieDomainEntity movieDomainEntity) {
        if (movieDomainEntity == null) {
            return null;
        }

        List<CategoryDomainEntity> movieCategories = listAllMovieCategoryActiveByMovieIdOutputPort
                .findAllByMovieId(movieDomainEntity.getId());

        return new MovieDomainEntity(movieDomainEntity.getId(),
                movieDomainEntity.getTitle(),
                movieDomainEntity.getPosterUrl(),
                movieDomainEntity.getSynopsis(),
                movieDomainEntity.getDurationMinutes(),
                movieDomainEntity.getDirector(),
                movieDomainEntity.getClassification(),
                movieDomainEntity.getReleaseDate(),
                movieDomainEntity.isActive(),
                movieCategories);
    }
}
