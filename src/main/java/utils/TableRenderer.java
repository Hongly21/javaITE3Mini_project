package utils;

import model.Movie;
import model.MovieResponse;
import model.MovieDetail;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;

public class TableRenderer {

    public static void displayHeader() {
        System.out.println("\n███╗   ███╗ ██████╗ ██╗   ██╗██╗███████╗    ███████╗███████╗███████╗██████╗  ██████╗██╗  ██╗");
        System.out.println("████╗ ████║██╔═══██╗██║   ██║██║██╔════╝    ██╔════╝██╔════╝██╔════╝██╔══██╗██╔════╝██║  ██║");
        System.out.println("██╔████╔██║██║   ██║██║   ██║██║█████╗      ███████╗█████╗  █████╗  ██████╔╝██║     ███████║");
        System.out.println("██║╚██╔╝██║██║   ██║╚██╗ ██╔╝██║██╔══╝      ╚════██║██╔══╝  ██╔══╝  ██╔══██╗██║     ██╔══██║");
        System.out.println("██║ ╚═╝ ██║╚██████╔╝ ╚████╔╝ ██║███████╗    ███████║███████╗███████╗██║  ██║╚██████╗██║  ██║");
        System.out.println("╚═╝     ╚═╝ ╚═════╝   ╚═══╝  ╚═╝╚══════╝    ╚══════╝╚══════╝╚══════╝╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝\n");
    }

    public static void displayMovies(MovieResponse response) {
        Table table = new Table(5, BorderStyle.UNICODE_BOX_DOUBLE_BORDER, ShownBorders.ALL);

        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.CENTER);

        String[] columns = {"ID", "Title", "Release Date", "Rating", "Trailer"};
        for (String col : columns) {
            table.addCell(col, center);
        }

        if (response.getResults() != null) {
            int count = 0; // 1. Initialize the counter
            for (Movie movie : response.getResults()) {
                if (count >= 10) break; // 2. Stop after 10 items

                table.addCell(movie.getId() != null ? movie.getId().toString() : "N/A");
                table.addCell(movie.getTitle() != null ? movie.getTitle() : "N/A");
                table.addCell(movie.getReleaseDate() != null ? movie.getReleaseDate() : "N/A");
                table.addCell(movie.getVoteAverage() != null ? movie.getVoteAverage().toString() : "0.0");

                table.addCell(movie.getTrailerUrl());

                count++; // 3. Increment the counter
            }
        }

        System.out.println(table.render());
        System.out.printf("Page %d of %d | Total Results: %d\n",
                response.getPage(), response.getTotalPages(), response.getTotalResults());
    }
//    public static void displayMovies(MovieResponse response) {
//        Table table = new Table(5, BorderStyle.UNICODE_BOX_DOUBLE_BORDER, ShownBorders.ALL);
//
//        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.CENTER);
//
//        String[] columns = {"ID", "Title", "Release Date", "Rating", "Trailer"};
//        for (String col : columns) {
//            table.addCell(col, center);
//        }
//
////        if (response.getResults() != null) {
////            for (Movie movie : response.getResults()) {
////                table.addCell(movie.getId() != null ? movie.getId().toString() : "N/A");
////                table.addCell(movie.getTitle() != null ? movie.getTitle() : "N/A");
////                table.addCell(movie.getReleaseDate() != null ? movie.getReleaseDate() : "N/A");
////                table.addCell(movie.getVoteAverage() != null ? movie.getVoteAverage().toString() : "0.0");
////
////                // Note: Standard TMDB search doesn't return youtube links.
////                // We use a dummy format here as a placeholder.
////                table.addCell("https://www.youtube.com/results?search_query=" + (movie.getTitle() != null ? movie.getTitle().replace(" ", "+") : ""));
////            }
////        }
//
//
//        if (response.getResults() != null) {
//            for (Movie movie : response.getResults()) {
//                table.addCell(movie.getId() != null ? movie.getId().toString() : "N/A");
//                table.addCell(movie.getTitle() != null ? movie.getTitle() : "N/A");
//                table.addCell(movie.getReleaseDate() != null ? movie.getReleaseDate() : "N/A");
//                table.addCell(movie.getVoteAverage() != null ? movie.getVoteAverage().toString() : "0.0");
//
//                table.addCell(movie.getTrailerUrl());
//            }
//        }
//
//        System.out.println(table.render());
//        System.out.printf("Page %d of %d | Total Results: %d\n",
//                response.getPage(), response.getTotalPages(), response.getTotalResults());
//    }

    public static void displayMovieDetail(MovieDetail detail) {
        Table table = new Table(2, BorderStyle.UNICODE_BOX_DOUBLE_BORDER, ShownBorders.ALL);
        table.setColumnWidth(0, 20, 30);
        table.setColumnWidth(1, 50, 100);

        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.CENTER);
        table.addCell("MOVIE INFORMATION", center, 2);

        table.addCell("Title", center);
        table.addCell(detail.getTitle() != null ? detail.getTitle() : "N/A");

        table.addCell("Release", center);
        table.addCell(detail.getReleaseDate() != null ? detail.getReleaseDate() : "N/A");

        table.addCell("Rating", center);
        table.addCell(detail.getVoteAverage() != null ? detail.getVoteAverage() + " / 10" : "N/A");

        table.addCell("Runtime", center);
        table.addCell(detail.getRuntime() != null ? detail.getRuntime() + " min" : "N/A");

        table.addCell("Budget", center);
        table.addCell(detail.getBudget() != null ? "$" + String.format("%,d", detail.getBudget()) : "N/A");

        table.addCell("Genres", center);
        table.addCell(detail.getGenresAsString());

        table.addCell("Origin", center);
        String origin = (detail.getOriginCountry() != null && !detail.getOriginCountry().isEmpty())
                ? String.join(", ", detail.getOriginCountry()) : "N/A";
        table.addCell(origin);

        System.out.println(table.render());
    }
}