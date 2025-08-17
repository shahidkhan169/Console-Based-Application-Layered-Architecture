package repository.InMemoryDatabase;

import authService.SessionContext;
import model.Admin;
import model.Movie;
import repository.MovieRepository;

import java.util.*;

public class IMDMovieRepository implements MovieRepository {
    private static int idCounter=0;
    private Map<Integer, Movie> movies=new HashMap<>();

    public int generateId(){
        return ++idCounter;
    }

    @Override
    public void save(Movie movie,int adminId){
        movie.setId(generateId());
        movie.setAdminId(adminId);
        movies.put(movie.getId(),movie);
    }

    @Override
    public Movie getMovieById(int id) {
        return movies.get(id);
    }

    @Override
    public List<Movie> getAll() {
        return new ArrayList<>(movies.values());
    }

    @Override
    public Movie getMovieByAdminId(int adminId) {
        return movies.values().stream().filter(m->m.getAdminId()==adminId).findFirst().orElse(null);
    }

    @Override
    public List<Movie> getMovieByTitle(String title) {
        return movies.values().stream().filter(m->title.equalsIgnoreCase(m.getTitle())).toList();
    }
}
