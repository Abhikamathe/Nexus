package project.nexux.DAO;

import java.util.List;
import java.util.Optional;

import project.nexux.entity.Category;

public interface CategoryDAO {
	  List<Category> getAllCategories();

	    Optional<Category> getCategoryById(Long id);
}
