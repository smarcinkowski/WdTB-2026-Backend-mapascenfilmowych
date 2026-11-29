package pl.wsb.mapascenfilmowych.location.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.mapascenfilmowych.location.entity.FilmingLocation;

@DataJpaTest
class P2FilmingLocationRepositoryTest {
    @Autowired
    private FilmingLocationRepository locations;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Miejsca ze scenami nakręconymi w podanym okresie")
    void findsDistinctLocationsInPeriod() {
        assertThat(locations.findWithScenesFilmedBetween(LocalDate.of(1976, 3, 22), LocalDate.of(1976, 3, 24)))
                .extracting(FilmingLocation::getName)
                .containsExactlyInAnyOrder("Hotel Sidi Driss", "Hobbiton");
        assertThat(locations.findWithScenesFilmedBetween(LocalDate.of(1980, 1, 1), LocalDate.of(1980, 12, 31)))
                .isEmpty();
    }
}
