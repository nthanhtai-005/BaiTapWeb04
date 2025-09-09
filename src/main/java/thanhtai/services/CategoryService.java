package thanhtai.services;

import java.util.List;
import thanhtai.entity.Category;

public interface CategoryService {
    List<Category> findAll();
    List<Category> findByUserId(int userId);
    void insert(Category c);
    void update(Category c);
    void delete(int id);
}
