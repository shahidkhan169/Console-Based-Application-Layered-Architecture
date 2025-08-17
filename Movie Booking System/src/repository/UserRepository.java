package repository;

import model.User;

public interface UserRepository {
    User save(User user);
    User getUserById(int id);
    User getUserByEmail(String email);

}
