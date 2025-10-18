package com.codenbugs.movie.movie.infrastructure.outputadapters.persistence.entity;

import com.codenbugs.movie.movie.domain.model.MovieClassification;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;

@Entity(name = "movie")
@Table(name = "movie", schema = "movie")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class MovieDbEntity {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Column(nullable = false)
    private String title;

    @NonNull
    @Column(nullable = false)
    private String posterUrl;

    @NonNull
    @Column(nullable = false, columnDefinition = "TEXT")
    private String synopsis;

    @NonNull
    @Column(nullable = false)
    private Integer durationMinutes;

    @NonNull
    @Column(nullable = false)
    private String director;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private MovieClassification classification;

    @NonNull
    @Column(nullable = false)
    private LocalDate releaseDate;

    @NonNull
    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private boolean active;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
