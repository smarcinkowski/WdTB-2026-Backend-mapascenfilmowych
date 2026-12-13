package pl.wsb.mapascenfilmowych.scene.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.mapascenfilmowych.scene.application.LocationNotFoundException;
import pl.wsb.mapascenfilmowych.scene.application.MovieNotFoundException;
import pl.wsb.mapascenfilmowych.scene.application.SceneNotFoundException;

// wspólna obsługa błędów wszystkich kontrolerów: wyjątek z serwisu -> ProblemDetail
@RestControllerAdvice
public class ApiErrors {

    // GET /api/scenes/{id}: nie ma sceny o podanym id
    @ExceptionHandler(SceneNotFoundException.class)
    public ProblemDetail sceneNotFound(SceneNotFoundException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
        problem.setTitle("Nie znaleziono sceny");
        return problem;
    }

    // POST /api/scenes: nie ma filmu o podanym movieId
    @ExceptionHandler(MovieNotFoundException.class)
    public ProblemDetail movieNotFound(MovieNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // POST /api/scenes: nie ma lokalizacji o podanym filmingLocationId
    @ExceptionHandler(LocationNotFoundException.class)
    public ProblemDetail locationNotFound(LocationNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
