package com.example.springbootdemo.controller;

import com.example.springbootdemo.model.Category;
import com.example.springbootdemo.model.Product;
import com.example.springbootdemo.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> getAllCategory() {
        return categoryService.getAllCategories();
    }

    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.getCategory(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

   @PutMapping("/{id}")
   public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        Category categories = categoryService.updateCategory(id, category);
        if (categories == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(categories);
   }

   @DeleteMapping("/{id}")
   public ResponseEntity<Category> deleteCategory(@PathVariable Long id) {
       Category category = categoryService.getCategory(id);
       if (category == null) {
           return ResponseEntity.notFound().build();
       }
       categoryService.deleteCategory(id);
       return ResponseEntity.ok(category);
   }

   @PostMapping("/{id}/products")
   public ResponseEntity<Product> addProduct(@PathVariable Long id, @RequestBody Product product) {
        Category category = categoryService.getCategory(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        categoryService.addProductToCategory(id, product);
        return ResponseEntity.ok(product);
   }


}
