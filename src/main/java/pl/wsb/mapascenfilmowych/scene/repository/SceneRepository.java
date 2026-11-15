package pl.wsb.mapascenfilmowych.scene.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.mapascenfilmowych.scene.entity.Scene;

public interface SceneRepository extends JpaRepository<Scene, Long> {
    List<Scene> findByMovie_Title(String title);

    List<Scene> findByFilmingLocation_City(String city);

    List<Scene> findDistinctByCast_Actor_LastName(String lastName);
}
