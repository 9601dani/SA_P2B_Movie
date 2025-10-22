package com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.repository;

import com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.entity.MovieCategoryDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MovieCategoryDBRepository extends JpaRepository<MovieCategoryDbEntity, UUID> {
    List<MovieCategoryDbEntity> findAllByMovieId(UUID movieId);

}
