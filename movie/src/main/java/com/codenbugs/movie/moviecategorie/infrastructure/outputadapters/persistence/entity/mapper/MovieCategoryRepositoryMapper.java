package com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.entity.MovieCategoryDbEntity;
import org.springframework.stereotype.Component;

@Component
public class MovieCategoryRepositoryMapper {
    public MovieCategoryDbEntity toDbEntity(MovieCategoryDomainEntity movieCategoryDomainEntity) {
        if (movieCategoryDomainEntity == null) {
            return null;
        }

        return MovieCategoryDbEntity.builder()
                .categoryId(movieCategoryDomainEntity.getCategoryId())
                .movieId(movieCategoryDomainEntity.getMovieId())
                .build();

    }
    public MovieCategoryDomainEntity toDomainEntity(MovieCategoryDbEntity movieCategoryDbEntity) {
        if (movieCategoryDbEntity == null) {
            return null;
        }

        return new MovieCategoryDomainEntity(movieCategoryDbEntity.getMovieId(), movieCategoryDbEntity.getCategoryId());
    }
}
