package pl.wsb.mapascenfilmowych.scene.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.mapascenfilmowych.scene.entity.Scene;

public interface SceneRepository extends JpaRepository<Scene, Long> {
    @Query("""
            select l.country as country, count(s) as sceneCount, sum(s.durationSeconds) as totalSeconds
            from Scene s join s.filmingLocation l
            group by l.country
            order by count(s) desc, l.country asc
            """)
    List<CountrySceneSummary> summarizeByCountry();

    List<Scene> findByMovie_Title(String title);

    List<Scene> findByFilmingLocation_City(String city);

    List<Scene> findDistinctByCast_Actor_LastName(String lastName);
}
