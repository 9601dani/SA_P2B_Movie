package com.codenbugs.movie.category.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record CategoryResponseDto(
        UUID id,
        String name
) {
}
