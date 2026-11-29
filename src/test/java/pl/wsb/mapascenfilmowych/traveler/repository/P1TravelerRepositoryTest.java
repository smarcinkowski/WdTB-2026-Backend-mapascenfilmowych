package pl.wsb.mapascenfilmowych.traveler.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.mapascenfilmowych.traveler.entity.Traveler;

@DataJpaTest
class P1TravelerRepositoryTest {
    @Autowired
    private TravelerRepository travelers;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Podróżnicy według ulubionego filmu, alfabetycznie")
    void findsTravelersByFavoriteMovie() {
        assertThat(travelers.findByFavoriteMovie_TitleOrderByNicknameAsc("Lista Schindlera"))
                .extracting(Traveler::getNickname)
                .containsExactly("adam", "ola_w_trasie", "zosia");
        assertThat(travelers.findByFavoriteMovie_TitleOrderByNicknameAsc("Nieznany film")).isEmpty();
    }
}
