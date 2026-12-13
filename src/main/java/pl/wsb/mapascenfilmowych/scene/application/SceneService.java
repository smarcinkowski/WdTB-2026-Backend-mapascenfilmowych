package pl.wsb.mapascenfilmowych.scene.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.mapascenfilmowych.scene.repository.SceneRepository;

@Service
@Transactional(readOnly = true)
public class SceneService {

    private final SceneRepository scenes;

    public SceneService(SceneRepository scenes) {
        this.scenes = scenes;
    }
}
