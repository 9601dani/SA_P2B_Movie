package com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity.MovieDbEntity;

public class MovieRepositoryMapper {
    public MovieDomainEntity toDomainEntity(MovieDbEntity movieDbEntity) {return null;}
    public MovieDbEntity toDbEntity(MovieDomainEntity movieDomainEntity) {return null;}
}
