package pl.wsb.mapascenfilmowych.location.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.mapascenfilmowych.location.entity.FilmingLocation;

public interface FilmingLocationRepository extends JpaRepository<FilmingLocation, Long> {
    @Query("""
            select distinct l from Scene s join s.filmingLocation l
            where s.filmedOn between :from and :to
            """)
    List<FilmingLocation> findWithScenesFilmedBetween(@Param("from") LocalDate from, @Param("to") LocalDate to);
}
