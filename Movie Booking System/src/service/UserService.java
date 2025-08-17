package service;

import authService.SessionContext;
import model.Admin;
import model.Movie;
import model.User;
import repository.AdminRepository;
import repository.MovieRepository;
import repository.UserRepository;
import utils.AppException;
import utils.NotFound;
import utils.ValidationException;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    final private UserRepository userRepo;
    final private MovieRepository movieRepo;
    final private AdminRepository adminRepo;
    User currentUser=SessionContext.getCurrentUser();
    public UserService(UserRepository userRepo, MovieRepository movieRepo,AdminRepository adminRepo){
        this.userRepo=userRepo;
        this.movieRepo=movieRepo;
        this.adminRepo=adminRepo;
    }

    public String register(String name,String email,String password,String location){
        if(name==null || name.isEmpty()) throw new ValidationException("Name is Required");
        if(email==null || email.isEmpty()) throw new ValidationException("Email is Required");
        if(!email.contains("@") || !email.contains(".com")) throw new ValidationException("Enter valid email");
        if(password==null || password.isEmpty()) throw new ValidationException("Password is Required");
        if(location==null || location.isEmpty()) throw new ValidationException("Location is Required");
        if(password.length()<8) throw new ValidationException("Password must at least 8 characters");
        if(userRepo.getUserByEmail(email)!=null) throw new ValidationException("User Already Exists. Try another Email");

        User user=userRepo.save(new User(name,email,password,location));
        System.out.println(user);
        return "User Registered Successfully";
    }

    public String login(String email,String password){
        if(email==null || email.isEmpty()) throw new ValidationException("Email is Required");
        if(password==null || password.isEmpty()) throw new ValidationException("Password is Required");

        User user = userRepo.getUserByEmail(email);
        if(user==null) throw new NotFound("User not Found");
        if(!user.getPassword().equals(password)) throw new AppException("Password Incorrect");
        SessionContext.setCurrentUser(user);
        return "Login Successful";
    }

    public List<String> findAllTheatre(){
        List<Admin> admins=adminRepo.getAdminByLocation(currentUser.getLocation());
        return admins.stream().map(Admin::getTheatreName).toList();
    }

    public Movie findMovieByTheaterName(String theatreName){
        Admin admin=adminRepo.getAdminByTheaterName(theatreName);
        return movieRepo.getMovieByAdminId(admin.getId());
    }

    public List<String> findAllMovie(){
        List<Movie> movies=movieRepo.getAll();
        return movies.stream().map(Movie::getTitle).toList();
    }

    public List<String> findTheatreByMovieName(String title){
        List<Movie> movies=movieRepo.getMovieByTitle(title);
        List<Admin> admins=adminRepo.getAll();
        return movies.stream()
                .flatMap(m -> admins.stream()
                        .filter(a->a.getId()==m.getAdminId())
                        .filter(a->a.getLocation().equalsIgnoreCase(currentUser.getLocation()))
                        .map(Admin::getTheatreName)
        ).distinct().toList();
    }

    public String logOut(){
        SessionContext.clearCurrentUser();
        return "Logged out";
    }
}
