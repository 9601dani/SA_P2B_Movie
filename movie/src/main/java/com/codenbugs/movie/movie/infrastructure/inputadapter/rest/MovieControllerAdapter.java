package com.codenbugs.movie.movie.infrastructure.inputadapter.rest;

import com.codenbugs.movie.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.movie.movie.application.ports.input.FindMovieByIdInputPort;
import com.codenbugs.movie.movie.application.ports.input.ListAllMoviesActiveInputPort;
import com.codenbugs.movie.movie.application.ports.input.ListAllMoviesInputPort;
import com.codenbugs.movie.movie.infrastructure.inputadapter.dto.MovieResponseDto;
import com.codenbugs.movie.movie.infrastructure.inputadapter.mapper.MovieRestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
