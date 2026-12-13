package pl.wsb.mapascenfilmowych.scene.web;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.mapascenfilmowych.scene.application.SceneService;
import pl.wsb.mapascenfilmowych.scene.dto.NewSceneRequestDTO;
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

    // POST /api/scenes: dodanie sceny;
    @PostMapping
    public ResponseEntity<SceneResponseDTO> create(@Valid @RequestBody NewSceneRequestDTO request) {
        SceneResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
