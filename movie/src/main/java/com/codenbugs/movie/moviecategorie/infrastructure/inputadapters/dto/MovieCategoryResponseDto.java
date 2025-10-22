package com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;
@Builder(toBuilder = true)
public record MovieCategoryResponseDto(UUID id, UUID movieId, UUID categoryId) {

}
