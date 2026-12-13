package pl.wsb.mapascenfilmowych.scene.web;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.mapascenfilmowych.scene.application.SceneService;
import pl.wsb.mapascenfilmowych.scene.dto.SceneResponseDTO;

@RestController
@RequestMapping("/api/scenes")
public class SceneController {

    private final SceneService service;

    public SceneController(SceneService service) {
        this.service = service;
    }

    // GET /api/scenes: lista scen
    @GetMapping
    public List<SceneResponseDTO> all() {
        return service.all();
    }
}
