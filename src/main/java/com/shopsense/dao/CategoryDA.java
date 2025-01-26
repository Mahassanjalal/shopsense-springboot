package com.shopsense.dao;

import java.util.List;
import com.shopsense.entity.Category;
import com.shopsense.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryDA {
	@Autowired
	CategoryRepository categoryRepository;

	public List<Category> getCategories() {
		return categoryRepository.findAll();
	}

	public Category create(Category c) {
		return categoryRepository.save(c);
	}

	public boolean update(Category c) {
        categoryRepository.save(c);
        return true;
	}

	public boolean delete(int id) {
		if(categoryRepository.existsById(id)) {
			categoryRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
