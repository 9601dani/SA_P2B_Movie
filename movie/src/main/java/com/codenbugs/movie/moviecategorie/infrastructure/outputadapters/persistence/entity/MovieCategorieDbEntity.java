package com.codenbugs.movie.moviecategorie.infrastructure.outputadapters.persistence.entity;

import com.codenbugs.movie.moviecategorie.domain.model.MovieCategorieId;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;

@Entity(name = "moviecategorie")
@Table(name = "moviecategorie", schema = "movie")
@Data
@Builder(toBuilder = true)
@IdClass(MovieCategorieId.class)
@EqualsAndHashCode(of = {"movieId", "categoryId"})
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class MovieCategorieDbEntity {

    @Id
    @NonNull
    @Column(nullable = false)
    private UUID movieId;

    @Id
    @NonNull
    @Column(nullable = false)
    private UUID categoryId;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
