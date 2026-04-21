package service;

import model.MovieResponse;
import model.MovieDetail;

public interface MovieService {
    MovieResponse searchMovies(String query, int page);
    MovieDetail getMovieDetail(int movieId);
    String getMovieTrailerUrl(int movieId);
}