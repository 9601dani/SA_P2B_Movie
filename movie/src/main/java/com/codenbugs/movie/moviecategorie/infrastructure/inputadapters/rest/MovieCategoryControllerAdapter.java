package com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.rest;

import com.codenbugs.movie.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.movie.moviecategorie.application.ports.input.*;
import com.codenbugs.movie.moviecategorie.application.useCase.create.CreateMovieCategoryDto;
import com.codenbugs.movie.moviecategorie.application.useCase.update.UpdateMovieCategoryDto;
import com.codenbugs.movie.moviecategorie.domain.model.MovieCategoryDomainEntity;
import com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.dto.MovieCategoryRequestDto;
import com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.dto.MovieCategoryResponseDto;
import com.codenbugs.movie.moviecategorie.infrastructure.inputadapters.mapper.MovieCategoryRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/movie-categories")
@WebAdapter
@RequiredArgsConstructor
public class MovieCategoryControllerAdapter {

    private final MovieCategoryRestMapper mapper;
    private final CreateMovieCategoryInputPort createMovieCategoryInputPort;
    private final UpdateMovieCategoryInputPort updateMovieCategoryInputPort;
    private final DeleteMovieCategoryInputPort deleteMovieCategoryInputPort;
    private final ListAllMovieCategoryInputPort listAllMovieCategoryInputPort;
    private final GetMovieCategoryByIdInputPort getMovieCategoryByIdInputPort;

    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<List<MovieCategoryResponseDto>> findAll() {
        List<MovieCategoryResponseDto> list = listAllMovieCategoryInputPort.listAll()
                .stream()
                .map(mapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<MovieCategoryResponseDto> findById(@PathVariable UUID id) {
        try {
            MovieCategoryDomainEntity domain = getMovieCategoryByIdInputPort.getById(id);
            MovieCategoryResponseDto response = mapper.toResponseDto(domain);
            return ResponseEntity.ok(response);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Transactional
    public ResponseEntity<MovieCategoryResponseDto> create(@RequestBody @Valid MovieCategoryRequestDto dto) {
        CreateMovieCategoryDto createDto = dto.toDomain();
        MovieCategoryDomainEntity created = createMovieCategoryInputPort.create(createDto);
        MovieCategoryResponseDto response = mapper.toResponseDto(created);
        return ResponseEntity.created(URI.create("/v1/movie-categories/" + response.id())).body(response);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<MovieCategoryResponseDto> update(@PathVariable UUID id,
                                                           @RequestBody @Valid MovieCategoryRequestDto dto) {
        UpdateMovieCategoryDto updateDto = dto.toUpdateDomain();
        MovieCategoryDomainEntity updated = updateMovieCategoryInputPort.update(id, updateDto);

        return ResponseEntity.ok(mapper.toResponseDto(updated));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteMovieCategoryInputPort.delete(id);
        return ResponseEntity.noContent().build();
    }

}
