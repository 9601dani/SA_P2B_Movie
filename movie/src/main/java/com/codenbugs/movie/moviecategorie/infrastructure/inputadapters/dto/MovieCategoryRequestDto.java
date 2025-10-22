package com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.dto;

import java.util.UUID;
public record MovieCategoryRequestDto(UUID movieId, UUID categoryId) {}
