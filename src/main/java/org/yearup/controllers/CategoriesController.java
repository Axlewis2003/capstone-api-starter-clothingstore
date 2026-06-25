package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController                          // Makes this a REST controller
@RequestMapping("/categories")          // Maps to http://localhost:8080/categories
@CrossOrigin                            // Allows cross-site origin requests
public class CategoriesController {

    private final CategoryService categoryService;
    private final ProductService productService;

    @Autowired
    public CategoriesController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // GET all categories
    @GetMapping
    public List<Category> getAll() {
        return categoryService.getAllCategories();   // find and return all categories
    }

    // GET category by id
    @GetMapping("{id}")
    public ResponseEntity<Optional<Category>> getById(@PathVariable int id) {

        if(categoryService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(categoryService.getById(id));// get the category by id
    }



    // GET all products in a category
    // e.g. http://localhost:8080/categories/1/products
    @GetMapping("{categoryId}/products")
    public ResponseEntity<List<Product>>getProductsById(@PathVariable int categoryId) {
        if(categoryService.getById(categoryId).isEmpty())
        {return ResponseEntity.notFound().build();

        }

        return ResponseEntity.ok(productService.listByCategoryId(categoryId)); // get products by categoryId

    }

    // POST - add a new category (ADMIN only)
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        return ResponseEntity.status(201).body(categoryService.create(category));
    }

    // PUT - update category by id (ADMIN only)
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> updateCategory(@PathVariable int id, @RequestBody Category category) {

        //This checks to see if the id is empty and if it's empty we return a 404 status code
        if (categoryService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(categoryService.update(id, category)); // update and return 200 OK
    }

    // DELETE - delete category by id (ADMIN only)
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id) {

        if (categoryService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}