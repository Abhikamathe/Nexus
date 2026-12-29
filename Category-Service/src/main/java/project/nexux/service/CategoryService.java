package project.nexux.service;

import java.util.List;

import project.nexux.DTO.CategoryDTO;

public interface CategoryService {

	List<CategoryDTO> getAllCategories();

    CategoryDTO getCategoryById(Long id);
}
