package pl.wsb.mapascenfilmowych.scene.application;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.mapascenfilmowych.scene.dto.CountrySceneReportDTO;
import pl.wsb.mapascenfilmowych.scene.dto.SceneResponseDTO;
import pl.wsb.mapascenfilmowych.scene.repository.SceneRepository;

@Service
@Transactional(readOnly = true)
public class SceneService {

    private final SceneRepository scenes;

    public SceneService(SceneRepository scenes) {
        this.scenes = scenes;
    }

    public SceneResponseDTO byId(Long id) {
        return scenes.findById(id)
            .map(SceneResponseDTO::from)
            .orElseThrow(() -> new SceneNotFoundException(id));
    }

    public List<CountrySceneReportDTO> countryReport() {
        return scenes.summarizeByCountry().stream()
            .map(CountrySceneReportDTO::from)
            .toList();
    }
}
