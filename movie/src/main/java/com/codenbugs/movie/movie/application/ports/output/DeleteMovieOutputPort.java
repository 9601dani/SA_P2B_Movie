package com.codenbugs.movie.movie.application.ports.output;

import java.util.UUID;

public interface DeleteMovieOutputPort {
    void deleteById(UUID id);
}
