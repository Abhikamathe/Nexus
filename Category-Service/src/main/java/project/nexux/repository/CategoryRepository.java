package project.nexux.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import project.nexux.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{
	List<Category> findByIsActiveTrue();//get only active categories 

}
