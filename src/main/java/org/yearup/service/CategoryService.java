package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.repository.CategoryRepository;
import org.yearup.repository.ProductRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository)
    {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public List<Category> getAllCategories()
    {
        // get all categories
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // get category by id
        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Category not found"
                        )
                );
    }

// GET PRODUCTS BY CATEGORY

public List<Product> getProductsByCategory(Integer id) {

    getById(id);

    return productRepository.findByCategoryId(id);
}


public Category create(Category category)
    {
        // create a new category
        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category updatedCategory)
    {
        Category existingCategory =
                getById(categoryId);

        existingCategory.setName(
                updatedCategory.getName()
        );

        existingCategory.setDescription(
                updatedCategory.getDescription()
        );

        // update category and return the updated category
        return categoryRepository.save(existingCategory);
    }

    public void delete(int categoryId)
    {
        Category category = getById(categoryId);
        categoryRepository.delete(category);
        // delete category
    }
}
