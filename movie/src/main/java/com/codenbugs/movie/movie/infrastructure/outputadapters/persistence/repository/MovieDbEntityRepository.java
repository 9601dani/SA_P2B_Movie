package com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.repository;

import com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity.MovieDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MovieDbEntityRepository extends JpaRepository<MovieDbEntity, UUID> {
}
