package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        // get all categories
        return categoryRepository.findAll();
    }

    public Optional<Category> getById(int categoryId) {
        // get category by id
        return categoryRepository.findById(categoryId);
    }

    public Category create(Category category) {
        // create a new category
        return categoryRepository.save(category);
    }

    //The category here is a updated version of our current category!
    public Category update(int categoryId, Category category) {

        //If the category id is empty we throw it
        Category existing = categoryRepository.findById(categoryId).orElseThrow();

        //We set the updates with the new category from the parameters
        existing.setDescription(category.getDescription());
        existing.setName(category.getName());

        //We need to save our changes in the data base
        categoryRepository.save(existing);

        return existing;
    }

    public void delete(int categoryId) {
        // delete category
        Category existing = categoryRepository.findById(categoryId).orElseThrow();

        categoryRepository.delete(existing);
    }

}
