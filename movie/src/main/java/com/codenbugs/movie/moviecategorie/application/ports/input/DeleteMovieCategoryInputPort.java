package com.codenbugs.movie.moviecategorie.application.ports.input;

import java.util.UUID;

public interface DeleteMovieCategoryInputPort {
    void delete(UUID id);
}
