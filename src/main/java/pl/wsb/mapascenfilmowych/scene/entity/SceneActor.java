package pl.wsb.mapascenfilmowych.scene.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import pl.wsb.mapascenfilmowych.actor.entity.Actor;

@Entity
@Table(name = "scene_actor", uniqueConstraints = @UniqueConstraint(columnNames = { "scene_id", "actor_id" }))
public class SceneActor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scene_id", nullable = false)
    private Scene scene;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "actor_id", nullable = false)
    private Actor actor;

    @Column(name = "character_name", nullable = false, length = 80)
    private String characterName;

    @Column(name = "lead_role", nullable = false)
    private Boolean leadRole;

    @Column(name = "note", length = 200)
    private String note;

    protected SceneActor() {}

    public SceneActor(Scene scene, Actor actor, String characterName, Boolean leadRole, String note) {
        this.scene = scene;
        this.actor = actor;
        this.characterName = characterName;
        this.leadRole = leadRole;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public Scene getScene() {
        return scene;
    }

    public Actor getActor() {
        return actor;
    }

    public String getCharacterName() {
        return characterName;
    }

    public Boolean getLeadRole() {
        return leadRole;
    }

    public String getNote() {
        return note;
    }
}
