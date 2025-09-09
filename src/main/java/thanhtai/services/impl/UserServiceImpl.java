package thanhtai.services.impl;

import thanhtai.dao.UserDao;
import thanhtai.dao.impl.UserDaoImpl;
import thanhtai.entity.User;
import thanhtai.services.UserService;

public class UserServiceImpl implements UserService {
    private UserDao userDao = new UserDaoImpl();

    @Override
    public User login(String username, String password) {
        return userDao.login(username, password);
    }
}
