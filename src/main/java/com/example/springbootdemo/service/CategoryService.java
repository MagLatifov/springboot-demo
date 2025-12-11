package com.example.springbootdemo.service;

import com.example.springbootdemo.model.Category;
import com.example.springbootdemo.model.Product;
import com.example.springbootdemo.repository.CategoryRepository;
import com.example.springbootdemo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    // создание категории
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    //Чтение категории по id
    public Category getCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Категория не найдена."));
    }

    //обновление данных категории
    public Category updateCategory(Long id, Category category) {
        Category oldCategory = getCategory(id);
        oldCategory.setName(category.getName());
        oldCategory.setDescription(category.getDescription());
        return categoryRepository.save(oldCategory);
    }

    //Удаление категории
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    //непосредственная работа с продуктами , которая относится к категории
    public Product addProductToCategory(Long category_id, Product product) {
        Category category = getCategory(category_id);
        category.addProductCategory(product);
        return productRepository.save(product);
    }

}
