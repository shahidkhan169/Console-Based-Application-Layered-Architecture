import repository.AdminRepository;
import repository.InMemoryDatabase.IMDAdminRepository;
import repository.InMemoryDatabase.IMDMovieRepository;
import repository.InMemoryDatabase.IMDUserRepository;
import repository.MovieRepository;
import repository.UserRepository;
import service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        UserRepository userRepo=new IMDUserRepository();
        MovieRepository movieRepo=new IMDMovieRepository();
        AdminRepository adminRepo=new IMDAdminRepository();
        UserService userService=new UserService(userRepo,movieRepo,adminRepo);

        String name="Shahid";
        String email="shahid@gmail.com";
        String password="123456789";
        String location="Kumbakonam";
        String res=userService.register(name,email,password,location);
        System.out.println(res);
        res=userService.login(email,password);
        System.out.println(res);
    }
}