package pl.wsb.mapascenfilmowych.scene.dto;

import pl.wsb.mapascenfilmowych.scene.repository.CountrySceneSummary;

public class CountrySceneReportDTO {

    private final String country;
    private final long sceneCount;
    private final Long totalSeconds;

    public CountrySceneReportDTO(String country, long sceneCount, Long totalSeconds) {
        this.country = country;
        this.sceneCount = sceneCount;
        this.totalSeconds = totalSeconds;
    }

    public static CountrySceneReportDTO from(CountrySceneSummary summary) {
        return new CountrySceneReportDTO(
            summary.getCountry(),
            summary.getSceneCount(),
            summary.getTotalSeconds()
        );
    }

    public String getCountry() {
        return country;
    }

    public long getSceneCount() {
        return sceneCount;
    }

    public Long getTotalSeconds() {
        return totalSeconds;
    }
}
