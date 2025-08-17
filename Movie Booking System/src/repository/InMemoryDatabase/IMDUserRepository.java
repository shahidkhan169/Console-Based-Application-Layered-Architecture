package repository.InMemoryDatabase;

import model.User;
import repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

public class IMDUserRepository implements UserRepository {
    public static int idCounter=0;
    public Map<Integer, User> users = new HashMap<>();

    public int generateId(){
        return ++idCounter;
    }

    @Override
    public User save(User user) {
        user.setId(generateId());
        users.put(user.getId(),user);
        return user;
    }

    @Override
    public User getUserById(int id) {
        return users.get(id);
    }

    public User getUserByEmail(String email){
         return users.values().stream().filter(u->u.getEmail().equalsIgnoreCase(email)).findFirst().orElse(null);
    }
}
