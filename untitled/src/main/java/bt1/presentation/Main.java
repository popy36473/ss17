package bt1.presentation;

import bt1.dao.MovieDAO;
import bt1.entity.Movie;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final MovieDAO movieDAO = new MovieDAO();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();

            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addMovie();
                        break;

                    case 2:
                        showMovies();
                        break;

                    case 3:
                        updateMovie();
                        break;

                    case 4:
                        deleteMovie();
                        break;

                    case 0:
                        System.out.println("Exit program.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
                choice = -1;
            }

        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n========== MOVIE MANAGEMENT MENU ==========");
        System.out.println("1. Add movie");
        System.out.println("2. List movies");
        System.out.println("3. Update movie");
        System.out.println("4. Delete movie");
        System.out.println("0. Exit");
        System.out.println("===========================================");
    }

    private static void addMovie() {
        try {
            System.out.print("Enter movie title: ");
            String title = sc.nextLine();

            System.out.print("Enter director: ");
            String director = sc.nextLine();

            System.out.print("Enter release year: ");
            int year = Integer.parseInt(sc.nextLine());

            if (title.trim().isEmpty() || director.trim().isEmpty()) {
                System.out.println("Title and director cannot be empty!");
                return;
            }

            Movie movie = new Movie(title, director, year);

            boolean result = movieDAO.addMovie(movie);

            if (result) {
                System.out.println("Movie added successfully!");
            } else {
                System.out.println("Failed to add movie!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Release year must be a number!");
        }
    }

    private static void showMovies() {
        List<Movie> movies = movieDAO.listMovies();

        System.out.println("\n================ MOVIE LIST ================");
        System.out.printf("%-5s %-25s %-25s %-10s%n", "ID", "Title", "Director", "Year");
        System.out.println("---------------------------------------------------------------");

        if (movies.isEmpty()) {
            System.out.println("No movies found.");
            return;
        }

        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }

    private static void updateMovie() {
        try {
            System.out.print("Enter movie ID to update: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new title: ");
            String title = sc.nextLine();

            System.out.print("Enter new director: ");
            String director = sc.nextLine();

            System.out.print("Enter new release year: ");
            int year = Integer.parseInt(sc.nextLine());

            if (title.trim().isEmpty() || director.trim().isEmpty()) {
                System.out.println("Title and director cannot be empty!");
                return;
            }

            Movie movie = new Movie(id, title, director, year);

            boolean result = movieDAO.updateMovie(movie);

            if (result) {
                System.out.println("Movie updated successfully!");
            } else {
                System.out.println("Failed to update movie!");
            }

        } catch (NumberFormatException e) {
            System.out.println("ID and release year must be numbers!");
        }
    }

    private static void deleteMovie() {
        try {
            System.out.print("Enter movie ID to delete: ");
            int id = Integer.parseInt(sc.nextLine());

            boolean result = movieDAO.deleteMovie(id);

            if (result) {
                System.out.println("Movie deleted successfully!");
            } else {
                System.out.println("Failed to delete movie!");
            }

        } catch (NumberFormatException e) {
            System.out.println("ID must be a number!");
        }
    }
}