package com.codenbugs.movie.movie.application.usecase.deletemovie;

import com.codenbugs.movie.common.application.annotations.UseCase;
import com.codenbugs.movie.movie.application.ports.input.DeleteMovieInputPort;
import com.codenbugs.movie.movie.application.ports.output.DeleteMovieOutputPort;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class DeleteMovieUseCase implements DeleteMovieInputPort {

    private final DeleteMovieOutputPort deleteMovieOutputPort;

    @Override
    public void delete(UUID id) {
        deleteMovieOutputPort.deleteById(id);
    }
}
