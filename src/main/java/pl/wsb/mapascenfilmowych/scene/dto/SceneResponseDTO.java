package pl.wsb.mapascenfilmowych.scene.dto;

import java.time.LocalDate;
import pl.wsb.mapascenfilmowych.scene.entity.Scene;

public class SceneResponseDTO {

    private final Long id;
    private final String title;
    private final String description;
    private final Integer startSecond;
    private final Integer durationSeconds;
    private final LocalDate filmedOn;
    private final String movieTitle;
    private final String locationName;
    private final String country;

    public SceneResponseDTO(
        Long id,
        String title,
        String description,
        Integer startSecond,
        Integer durationSeconds,
        LocalDate filmedOn,
        String movieTitle,
        String locationName,
        String country
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startSecond = startSecond;
        this.durationSeconds = durationSeconds;
        this.filmedOn = filmedOn;
        this.movieTitle = movieTitle;
        this.locationName = locationName;
        this.country = country;
    }

    // mapowanie encja -> DTO w jednym miejscu; wołane w serwisie
    public static SceneResponseDTO from(Scene scene) {
        return new SceneResponseDTO(
            scene.getId(),
            scene.getTitle(),
            scene.getDescription(),
            scene.getStartSecond(),
            scene.getDurationSeconds(),
            scene.getFilmedOn(),
            scene.getMovie().getTitle(),
            scene.getFilmingLocation().getName(),
            scene.getFilmingLocation().getCountry()
        );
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

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getLocationName() {
        return locationName;
    }

    public String getCountry() {
        return country;
    }
}
