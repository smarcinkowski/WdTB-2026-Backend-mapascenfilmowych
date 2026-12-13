package pl.wsb.mapascenfilmowych.scene.application;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.mapascenfilmowych.location.entity.FilmingLocation;
import pl.wsb.mapascenfilmowych.location.repository.FilmingLocationRepository;
import pl.wsb.mapascenfilmowych.movie.entity.Movie;
import pl.wsb.mapascenfilmowych.movie.repository.MovieRepository;
import pl.wsb.mapascenfilmowych.scene.dto.NewSceneRequestDTO;
import pl.wsb.mapascenfilmowych.scene.dto.SceneResponseDTO;
import pl.wsb.mapascenfilmowych.scene.entity.Scene;
import pl.wsb.mapascenfilmowych.scene.repository.SceneRepository;

@Service
@Transactional(readOnly = true)
public class SceneService {

    private final SceneRepository scenes;
    private final MovieRepository movies;
    private final FilmingLocationRepository locations;

    public SceneService(SceneRepository scenes, MovieRepository movies, FilmingLocationRepository locations) {
        this.scenes = scenes;
        this.movies = movies;
        this.locations = locations;
    }

    // lista wszystkich scen
    public List<SceneResponseDTO> all() {
        return scenes.findAll().stream()
            .map(SceneResponseDTO::from)
            .toList();
    }

    // dodanie sceny
    @Transactional
    public SceneResponseDTO create(NewSceneRequestDTO request) {
        Movie movie = movies.findById(request.getMovieId())
            .orElseThrow(() -> new MovieNotFoundException(request.getMovieId()));
        FilmingLocation location = locations.findById(request.getFilmingLocationId())
            .orElseThrow(() -> new LocationNotFoundException(request.getFilmingLocationId()));

        Scene saved = scenes.save(new Scene(
            request.getTitle(),
            request.getDescription(),
            request.getStartSecond(),
            request.getDurationSeconds(),
            request.getFilmedOn(),
            movie,
            location
        ));
        return SceneResponseDTO.from(saved);
    }
}
