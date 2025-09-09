package thanhtai.dao.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import thanhtai.dao.UserDao;
import thanhtai.entity.User;
import thanhtai.configs.*;

public class UserDaoImpl implements UserDao {

    @Override
    public User login(String username, String password) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u WHERE u.username = :username AND u.password = :password";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("username", username.trim());
            query.setParameter("password", password.trim());

            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
}
