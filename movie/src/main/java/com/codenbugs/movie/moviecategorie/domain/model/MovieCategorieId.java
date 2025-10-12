package com.codenbugs.movie.moviecategorie.domain.model;

import java.util.UUID;

public class MovieCategorieId {
    private final UUID movieId;
    private final UUID categoryId;

    public MovieCategorieId(UUID movieId, UUID categoryId) {
        this.movieId = movieId;
        this.categoryId = categoryId;
    }

    public UUID getMovieId() {
        return movieId;
    }
    public UUID getCategoryId() {
        return categoryId;
    }

    public static MovieCategorieId generate(UUID movieId, UUID categoryId) {
        return new MovieCategorieId(movieId, categoryId);
    }
}
