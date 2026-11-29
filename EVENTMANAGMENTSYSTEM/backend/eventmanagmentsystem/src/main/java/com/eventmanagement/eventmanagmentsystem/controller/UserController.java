package com.eventmanagement.eventmanagmentsystem.controller;
import com.eventmanagement.eventmanagmentsystem.model.User; import com.eventmanagement.eventmanagmentsystem.repository.UserRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/users") public class UserController {
 private final UserRepository repo; public UserController(UserRepository r){repo=r;}
 @GetMapping public List<User> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<User> one(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build(); repo.deleteById(id); return ResponseEntity.noContent().build();}
}
