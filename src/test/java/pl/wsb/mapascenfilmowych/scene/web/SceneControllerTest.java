package pl.wsb.mapascenfilmowych.scene.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:scene-controller-test;DB_CLOSE_DELAY=-1")
@AutoConfigureMockMvc
class SceneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsSceneById() throws Exception {
        mockMvc.perform(get("/api/scenes/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.title").isNotEmpty());
    }

    @Test
    void returnsNotFoundProblemForMissingScene() throws Exception {
        mockMvc.perform(get("/api/scenes/999"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.title").value("Nie znaleziono sceny"))
            .andExpect(jsonPath("$.detail").isNotEmpty());
    }

    @Test
    void returnsCountrySceneReport() throws Exception {
        mockMvc.perform(get("/api/scenes/report/countries"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].country").value("Polska"))
            .andExpect(jsonPath("$[0].sceneCount").value(15))
            .andExpect(jsonPath("$[0].totalSeconds").value(2730));
    }
}
