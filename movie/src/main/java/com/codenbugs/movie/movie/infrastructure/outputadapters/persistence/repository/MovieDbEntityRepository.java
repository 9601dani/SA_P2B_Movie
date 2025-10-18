package com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.repository;

import com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity.MovieDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MovieDbEntityRepository extends JpaRepository<MovieDbEntity, UUID> {
    List<MovieDbEntity> findAllByActiveTrueOrderByCreatedAtDesc();
}
