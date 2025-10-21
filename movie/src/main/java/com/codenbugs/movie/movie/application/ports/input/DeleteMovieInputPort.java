package com.codenbugs.movie.movie.application.ports.input;

import java.util.UUID;

public interface DeleteMovieInputPort {
    void delete(UUID id);
}
