package pl.wsb.mapascenfilmowych.scene.application;

public class SceneNotFoundException extends RuntimeException {

    public SceneNotFoundException(Long id) {
        super("Nie znaleziono sceny o id " + id);
    }
}
