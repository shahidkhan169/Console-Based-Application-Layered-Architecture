package repository;

import model.Movie;

import java.util.List;

public interface MovieRepository {
    void save(Movie movie,int adminId);
    Movie getMovieById(int id);
    List<Movie> getAll();
    Movie getMovieByAdminId(int adminId);
    List<Movie> getMovieByTitle(String title);
}
