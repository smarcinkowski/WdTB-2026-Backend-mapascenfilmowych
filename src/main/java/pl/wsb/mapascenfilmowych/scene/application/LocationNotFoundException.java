package pl.wsb.mapascenfilmowych.scene.application;

public class LocationNotFoundException extends RuntimeException {

    public LocationNotFoundException(Long id) {
        super("Nie ma lokalizacji o id " + id);
    }
}
