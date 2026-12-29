package project.nexux.DAO;

import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import project.nexux.entity.Category;
import project.nexux.repository.CategoryRepository;

@Component
public class CategoryDAOImpl implements CategoryDAO {
	 
	 @Autowired
	    private CategoryRepository categoryRepository;

	    @Override
	    public List<Category> getAllCategories() {

	        return categoryRepository.findByIsActiveTrue();
	    }

	    @Override
	    public Optional<Category> getCategoryById(Long id) {

	        return categoryRepository.findById(id);
	    }	  
	}

	

	


