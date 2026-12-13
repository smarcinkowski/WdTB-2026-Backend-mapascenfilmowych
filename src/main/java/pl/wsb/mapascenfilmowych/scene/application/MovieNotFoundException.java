package pl.wsb.mapascenfilmowych.scene.application;

public class MovieNotFoundException extends RuntimeException {

    public MovieNotFoundException(Long id) {
        super("Nie ma filmu o id " + id);
    }
}
