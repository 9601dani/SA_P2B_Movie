package com.codenbugs.movie.movie.infrastructure.inputadapter.rest;

import com.codenbugs.movie.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.movie.movie.application.ports.input.*;
import com.codenbugs.movie.movie.application.usecase.createmovie.CreateMovieDto;
import com.codenbugs.movie.movie.application.usecase.updatemovie.UpdateMovieDto;
import com.codenbugs.movie.movie.domain.model.MovieDomainEntity;
import com.codenbugs.movie.movie.infrastructure.inputadapter.dto.MovieRequestDto;
import com.codenbugs.movie.movie.infrastructure.inputadapter.dto.MovieResponseDto;
import com.codenbugs.movie.movie.infrastructure.inputadapter.mapper.MovieRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/movies")
@WebAdapter
@RequiredArgsConstructor
public class MovieControllerAdapter {

    private final MovieRestMapper mapper;
    private final ListAllMoviesActiveInputPort findingAllMoviesActiveInputPort;
    private final FindMovieByIdInputPort findMovieByIdInputPort;
    private final ListAllMoviesInputPort findAllMoviesInputPort;
    private final CreateMovieInputPort createMovieInputPort;
    private final DeleteMovieInputPort deleteMovieInputPort;
    private final UpdateMovieInputPort updateMovieInputPort;


    @GetMapping("/is-active")
    @Transactional(readOnly = true)
    public ResponseEntity<List<MovieResponseDto>>  findAllMoviesActive() {
        List<MovieResponseDto> movies = findingAllMoviesActiveInputPort.findAllMoviesActive()
                .stream()
                .map(mapper::toMovieResponseDto)
                .toList();

        return ResponseEntity.ok(movies);
    }

    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<List<MovieResponseDto>>  findAllMovies() {
        List<MovieResponseDto> movies = findAllMoviesInputPort.findAllMovies()
                .stream()
                .map(mapper::toMovieResponseDto)
                .toList();

        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<MovieResponseDto> findMovieById(@PathVariable UUID id) {
        MovieResponseDto movie = mapper.toMovieResponseDto(findMovieByIdInputPort.findById(id));
        return ResponseEntity.ok(movie);
    }

    @PostMapping
    @Transactional
    public ResponseEntity<MovieResponseDto> createMovie(@RequestBody @Valid MovieRequestDto movieRequestDto) {

        CreateMovieDto movieDto = movieRequestDto.toDomain(); // Mapeo aquí
        MovieDomainEntity movieDomain = createMovieInputPort.create(movieDto);

        MovieResponseDto movieResponseDto = mapper.toMovieResponseDto(movieDomain); // Usa el nuevo nombre del método
        return ResponseEntity.status(HttpStatus.CREATED).body(movieResponseDto);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<MovieResponseDto> updateMovie(@PathVariable UUID id, @RequestBody @Valid MovieRequestDto movieRequestDto) {

        UpdateMovieDto updateMovieDto = movieRequestDto.toUpdateDomain(); // Mapeo aquí
        MovieDomainEntity movieDomain = updateMovieInputPort.update(id, updateMovieDto); // Pasa el ID y el DTO

        MovieResponseDto movieResponseDto = mapper.toMovieResponseDto(movieDomain);
        return ResponseEntity.status(HttpStatus.OK).body(movieResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable java.util.UUID id) {
        deleteMovieInputPort.delete(id);
        return ResponseEntity.noContent().build();
    }
}
