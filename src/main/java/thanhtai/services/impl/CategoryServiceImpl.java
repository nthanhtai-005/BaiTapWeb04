package thanhtai.services.impl;

import java.util.List;
import thanhtai.dao.CategoryDao;
import thanhtai.dao.impl.CategoryDaoImpl;
import thanhtai.entity.Category;
import thanhtai.services.CategoryService;

public class CategoryServiceImpl implements CategoryService {
    private CategoryDao dao = new CategoryDaoImpl();

    @Override
    public List<Category> findAll() {
        return dao.findAll();
    }

    @Override
    public List<Category> findByUserId(int userId) {
        return dao.findByUserId(userId);
    }

    @Override
    public void insert(Category c) {
        dao.insert(c);
    }

    @Override
    public void update(Category c) {
        dao.update(c);
    }

    @Override
    public void delete(int id) {
        dao.delete(id);
    }
}
