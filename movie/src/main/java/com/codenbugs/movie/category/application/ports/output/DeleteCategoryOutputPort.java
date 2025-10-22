package com.codenbugs.movie.category.application.ports.output;

import java.util.UUID;
public interface DeleteCategoryOutputPort {
    void deleteById(UUID id);
}
