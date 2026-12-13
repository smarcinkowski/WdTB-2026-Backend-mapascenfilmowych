package pl.wsb.mapascenfilmowych.scene.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

// dane od klienta przy dodawaniu sceny; id nadaje baza, więc go tu nie ma
public class NewSceneRequestDTO {

    @NotBlank
    @Size(max = 120)
    private String title;

    @Size(max = 500)
    private String description;

    @NotNull
    @PositiveOrZero
    private Integer startSecond;

    @Positive
    private Integer durationSeconds;

    @PastOrPresent
    private LocalDate filmedOn;

    @NotNull
    private Long movieId;

    @NotNull
    private Long filmingLocationId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStartSecond() {
        return startSecond;
    }

    public void setStartSecond(Integer startSecond) {
        this.startSecond = startSecond;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public LocalDate getFilmedOn() {
        return filmedOn;
    }

    public void setFilmedOn(LocalDate filmedOn) {
        this.filmedOn = filmedOn;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public Long getFilmingLocationId() {
        return filmingLocationId;
    }

    public void setFilmingLocationId(Long filmingLocationId) {
        this.filmingLocationId = filmingLocationId;
    }
}
