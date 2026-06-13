package lesson1;

import java.util.ArrayList;

public class MovieManager<T> {

    private ArrayList<T> movies = new ArrayList<>();

    public void addMovie(T movie) {
        movies.add(movie);
    }

    public ArrayList<T> getMovies() {
        return movies;
    }

    public void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim trống!");
            return;
        }

        for (T movie : movies) {
            System.out.println(movie);
        }
    }

    public Movie findById(int id) {
        for (T item : movies) {
            Movie movie = (Movie) item;

            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    public boolean deleteMovie(int id) {
        Movie movie = findById(id);

        if (movie != null) {
            movies.remove(movie);
            return true;
        }
        return false;
    }

    public Movie searchByTitle(String title) {
        for (T item : movies) {
            Movie movie = (Movie) item;

            if (movie.getTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }
        return null;
    }

    public void filterByRating(double minRating) {
        boolean found = false;

        for (T item : movies) {
            Movie movie = (Movie) item;

            if (movie.getRating() > minRating) {
                System.out.println(movie);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có phim nào phù hợp!");
        }
    }
}