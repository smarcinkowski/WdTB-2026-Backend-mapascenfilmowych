package pl.wsb.mapascenfilmowych.scene.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.mapascenfilmowych.scene.application.SceneNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(SceneNotFoundException.class)
    public ProblemDetail sceneNotFound(SceneNotFoundException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
        problem.setTitle("Nie znaleziono sceny");
        return problem;
    }
}
