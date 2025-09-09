package thanhtai.dao;

import java.util.List;
import thanhtai.entity.Category;

public interface CategoryDao {
	List<Category> findAll();

	List<Category> findByUserId(int userId);

	Category findById(int id);
	
	void insert(Category category);

	void update(Category category);

	void delete(int id);
}
