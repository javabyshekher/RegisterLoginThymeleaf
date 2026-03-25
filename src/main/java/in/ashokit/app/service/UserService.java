package in.ashokit.app.service;

import in.ashokit.app.entity.User;
import in.ashokit.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository repo;

    public boolean registerUser(User user) {
        if(repo.existsByUsername(user.getUsername()) == 1L)
            return false;
        else {
            repo.save(user);
            return true;
        }
    }
    public User loginUser(User user) {
        User userFromDB = repo.findByEmail(user.getEmail());
        if(userFromDB != null) {
            if(userFromDB.getPassword().equals(user.getPassword()))
                return userFromDB;
        }
        return null;
    }
}
