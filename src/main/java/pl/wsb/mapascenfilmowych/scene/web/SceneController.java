package pl.wsb.mapascenfilmowych.scene.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.mapascenfilmowych.scene.application.SceneService;

@RestController
@RequestMapping("/api/scenes")
public class SceneController {

    private final SceneService service;

    public SceneController(SceneService service) {
        this.service = service;
    }
}
