package pl.wsb.mapascenfilmowych.scene.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class P3SceneRepositoryTest {
    @Autowired
    private SceneRepository scenes;

    @Test
    @DisplayName("P3 Liczba i łączny czas scen według kraju")
    void summarizesScenesByCountry() {
        List<CountrySceneSummary> result = scenes.summarizeByCountry();
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getCountry()).isEqualTo("Polska");
        assertThat(result.get(0).getSceneCount()).isEqualTo(15);
        assertThat(result.get(0).getTotalSeconds()).isEqualTo(2730L);
        assertThat(result).filteredOn(row -> row.getCountry().equals("Tunezja"))
                .singleElement().satisfies(row -> {
                    assertThat(row.getSceneCount()).isEqualTo(1);
                    assertThat(row.getTotalSeconds()).isEqualTo(60L);
                });
        assertThat(result).extracting(CountrySceneSummary::getSceneCount)
                .isSortedAccordingTo(java.util.Comparator.reverseOrder());
    }
}
