package thanhtai.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import thanhtai.configs.JPAConfig;
import thanhtai.dao.CategoryDao;
import thanhtai.entity.Category;

public class CategoryDaoImpl implements CategoryDao {

	@Override
	public List<Category> findAll() {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			TypedQuery<Category> query = em.createQuery("SELECT c FROM Category c", Category.class);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public List<Category> findByUserId(int userId) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			TypedQuery<Category> query = em.createQuery("SELECT c FROM Category c WHERE c.user.id = :uid",
					Category.class);
			query.setParameter("uid", userId);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public Category findById(int id) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			return em.find(Category.class, id);
		} finally {
			em.close();
		}
	}

	@Override
	public void update(Category category) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(category);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	@Override
	public void delete(int id) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			Category c = em.find(Category.class, id);
			if (c != null) {
				em.getTransaction().begin();
				em.remove(c);
				em.getTransaction().commit();
			}
		} finally {
			em.close();
		}
	}

	@Override
	public void insert(Category c) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
}
