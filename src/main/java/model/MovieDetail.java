package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieDetail {
    private Integer id;
    private String title;

    @JsonProperty("release_date")
    private String releaseDate;

    @JsonProperty("vote_average")
    private Double voteAverage;

    private Integer runtime;
    private Long budget;
    private List<Genre> genres;

    @JsonProperty("origin_country")
    private List<String> originCountry;

    // Inner class for Genres array
    @Getter @Setter @NoArgsConstructor @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Genre {
        private String name;
    }

    // Helper to format genres as a single string
    public String getGenresAsString() {
        if (genres == null) return "N/A";
        return genres.stream().map(Genre::getName).collect(Collectors.joining(", "));
    }
}