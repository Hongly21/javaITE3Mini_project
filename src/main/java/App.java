import model.Movie;
import model.MovieResponse;
import model.MovieDetail;
import service.MovieService;
import service.MovieServiceImpl;
import utils.TableRenderer;

import java.util.Scanner;

public class App {
    public static final MovieService service = new MovieServiceImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            TableRenderer.displayHeader();
            System.out.print("[-] Enter movie title: ");
            String query = scanner.nextLine().trim();

            if (query.isEmpty()) {
                System.out.println("Title cannot be empty. Try again.");
                continue;
            }

            int currentPage = 1;
            boolean viewingResults = true;

            while (viewingResults) {
                MovieResponse response = service.searchMovies(query, currentPage);

                if (response.getResults().isEmpty()) {
                    System.out.println("No movies found for: " + query);
                    break;
                }

                // NEW: Fetch trailers for the current page of movies
                for (Movie movie : response.getResults()) {
                    movie.setTrailerUrl(service.getMovieTrailerUrl(movie.getId()));
                }

                TableRenderer.displayMovies(response);

                System.out.println("""
                        [n]  Next Page        
                        [p]  Previous Page   
                        [g]  Go To
                        [md] Movie Detail
                        [b] Back
                        [e] Exit
                        """);
                System.out.print("[-] Choose an option: ");
                String option = scanner.nextLine().trim().toLowerCase();

                switch (option) {
                    case "n" -> {
                        if (currentPage < response.getTotalPages()) currentPage++;
                        else System.out.println("Already on the last page.");
                    }
                    case "p" -> {
                        if (currentPage > 1) currentPage--;
                        else System.out.println("Already on the first page.");
                    }
                    case "g" -> {
                        System.out.print("Enter page number: ");
                        try {
                            int page = Integer.parseInt(scanner.nextLine().trim());
                            if (page >= 1 && page <= response.getTotalPages()) {
                                currentPage = page;
                            } else {
                                System.out.println("Invalid page number.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                        }
                    }
                    case "md" -> {
                        System.out.print("[-] Enter movie id: ");
                        try {
                            int movieId = Integer.parseInt(scanner.nextLine().trim());
                            MovieDetail detail = service.getMovieDetail(movieId);
                            TableRenderer.displayMovieDetail(detail);

                            System.out.println("\nPress Enter to return to the list...");
                            scanner.nextLine();
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid ID format.");
                        } catch (RuntimeException e) {
                            System.out.println("Could not fetch details. Make sure the ID is correct.");
                        }
                    }
                    case "b" -> viewingResults = false;
                    case "e" -> {
                        System.out.println("Exiting App...");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            }
        }
    }
}