package pl.wsb.mapascenfilmowych.scene.web;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.mapascenfilmowych.scene.application.SceneService;
import pl.wsb.mapascenfilmowych.scene.dto.CountrySceneReportDTO;
import pl.wsb.mapascenfilmowych.scene.dto.SceneResponseDTO;

@RestController
@RequestMapping("/api/scenes")
public class SceneController {

    private final SceneService service;

    public SceneController(SceneService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public SceneResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/report/countries")
    public List<CountrySceneReportDTO> countryReport() {
        return service.countryReport();
    }
}
