package pl.wsb.mapascenfilmowych.traveler.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.mapascenfilmowych.traveler.entity.Traveler;

public interface TravelerRepository extends JpaRepository<Traveler, Long> {
    List<Traveler> findByFavoriteMovie_TitleOrderByNicknameAsc(String title);
}
