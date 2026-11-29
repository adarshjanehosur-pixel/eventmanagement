package com.eventmanagement.eventmanagmentsystem.controller;
import com.eventmanagement.eventmanagmentsystem.model.Category; import com.eventmanagement.eventmanagmentsystem.repository.CategoryRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/categories") public class CategoryController {
 private final CategoryRepository repo; public CategoryController(CategoryRepository r){repo=r;}
 @GetMapping public List<Category> all(){return repo.findAll();}
 @PostMapping public Category add(@RequestBody Category c){return repo.save(c);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
