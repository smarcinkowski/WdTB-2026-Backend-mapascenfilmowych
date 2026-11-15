package pl.wsb.mapascenfilmowych.scene.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import pl.wsb.mapascenfilmowych.location.entity.FilmingLocation;
import pl.wsb.mapascenfilmowych.movie.entity.Movie;

@Entity
@Table(name = "scene")
public class Scene {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 120)
    private String title;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "start_second", nullable = false)
    private Integer startSecond;

    @Column(name = "duration_seconds")
    private Integer durationSeconds;

    @Column(name = "filmed_on")
    private LocalDate filmedOn;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "filming_location_id", nullable = false)
    private FilmingLocation filmingLocation;

    @OneToMany(mappedBy = "scene")
    private List<SceneActor> cast = new ArrayList<>();

    protected Scene() {}

    public Scene(
        String title,
        String description,
        Integer startSecond,
        Integer durationSeconds,
        LocalDate filmedOn,
        Movie movie,
        FilmingLocation filmingLocation
    ) {
        this.title = title;
        this.description = description;
        this.startSecond = startSecond;
        this.durationSeconds = durationSeconds;
        this.filmedOn = filmedOn;
        this.movie = movie;
        this.filmingLocation = filmingLocation;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Integer getStartSecond() {
        return startSecond;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public LocalDate getFilmedOn() {
        return filmedOn;
    }

    public Movie getMovie() {
        return movie;
    }

    public FilmingLocation getFilmingLocation() {
        return filmingLocation;
    }

    public List<SceneActor> getCast() {
        return cast;
    }
}
