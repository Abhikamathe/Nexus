package project.nexux.service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import project.nexux.DAO.CategoryDAO;
import project.nexux.DTO.CategoryDTO;
import project.nexux.entity.Category;

@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    private CategoryDAO categoryDAO;

    @Override
    public List<CategoryDTO> getAllCategories() {

        List<Category> dbList = categoryDAO.getAllCategories();

        ArrayList<CategoryDTO> dtoList = new ArrayList<>();

        for (Category entity : dbList) {

            CategoryDTO dto = new CategoryDTO();

            BeanUtils.copyProperties(entity, dto);

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public CategoryDTO getCategoryById(Long id) {

        Category entity = categoryDAO.getCategoryById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                    )
                );

        CategoryDTO dto = new CategoryDTO();

        BeanUtils.copyProperties(entity, dto);

        return dto;
    }
}


