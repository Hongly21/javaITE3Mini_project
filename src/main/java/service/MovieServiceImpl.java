package service;

import com.fasterxml.jackson.databind.ObjectMapper;
import model.MovieResponse;
import model.MovieDetail;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class MovieServiceImpl implements MovieService {

    private static final String API_KEY = "8e3d3c6ceb4a132d3cefccaacbf611f4";
    private static final String BASE_URL = "https://api.themoviedb.org/3";

    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public MovieResponse searchMovies(String query, int page) {
        try {
            String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
            String url = String.format("%s/search/movie?query=%s&page=%d&api_key=%s",
                    BASE_URL, encodedQuery, page, API_KEY);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return mapper.readValue(response.body(), MovieResponse.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch movies: " + e.getMessage());
        }
    }

    @Override
    public MovieDetail getMovieDetail(int movieId) {
        try {
            String url = String.format("%s/movie/%d?api_key=%s", BASE_URL, movieId, API_KEY);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return mapper.readValue(response.body(), MovieDetail.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch movie details: " + e.getMessage());
        }
    }


    @Override
    public String getMovieTrailerUrl(int movieId) {
        try {
            String url = String.format("%s/movie/%d/videos?api_key=%s", BASE_URL, movieId, API_KEY);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            model.VideoResponse videoResponse = mapper.readValue(response.body(), model.VideoResponse.class);

            if (videoResponse.getResults() != null) {
                for (model.VideoResponse.Video video : videoResponse.getResults()) {
                    // Find the official YouTube trailer
                    if ("YouTube".equalsIgnoreCase(video.getSite()) && "Trailer".equalsIgnoreCase(video.getType())) {
                        return "https://www.youtube.com/watch?v=" + video.getKey();
                    }
                }
            }
            return "N/A";
        } catch (Exception e) {
            return "N/A";
        }
    }
}