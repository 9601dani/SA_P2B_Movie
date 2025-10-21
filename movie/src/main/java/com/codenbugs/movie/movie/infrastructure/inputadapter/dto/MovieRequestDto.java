package com.codenbugs.movie.movie.infrastructure.inputadapter.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record MovieRequestDto(
        String title,
        String posterUrl,
        String synopsis,
        Integer durationMinutes,
        String director,
        String classification,
        LocalDate releaseDate,
        Boolean active,
        List<UUID> categories
) {}
