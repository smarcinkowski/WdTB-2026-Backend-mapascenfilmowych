package pl.wsb.mapascenfilmowych.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.mapascenfilmowych.movie.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
