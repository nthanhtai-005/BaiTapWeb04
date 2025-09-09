package thanhtai.services;

import thanhtai.entity.User;

public interface UserService {
    User login(String username, String password);
}
