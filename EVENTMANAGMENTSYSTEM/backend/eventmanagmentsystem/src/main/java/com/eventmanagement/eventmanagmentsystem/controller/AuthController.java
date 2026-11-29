package com.eventmanagement.eventmanagmentsystem.controller;
import com.eventmanagement.eventmanagmentsystem.model.User;
import com.eventmanagement.eventmanagmentsystem.repository.UserRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/auth")
public class AuthController {
    private final UserRepository users; public AuthController(UserRepository users){this.users=users;}
    @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        String email=body.getOrDefault("email","").trim(), password=body.getOrDefault("password","");
        Optional<User> found=users.findByEmail(email);
        if(found.isEmpty() || !found.get().getPassword().equals(password)) return ResponseEntity.status(401).body(Map.of("message","Invalid email or password"));
        return ResponseEntity.ok(Map.of("token","demo-token-"+found.get().getId(),"user",found.get()));
    }
    @PostMapping("/register") public ResponseEntity<?> register(@RequestBody User user){
        if(user.getEmail()==null || user.getPassword()==null || user.getName()==null) return ResponseEntity.badRequest().body(Map.of("message","Name, email and password are required"));
        if(users.findByEmail(user.getEmail()).isPresent()) return ResponseEntity.status(409).body(Map.of("message","Email already registered"));
        user.setRole("USER"); users.save(user); return ResponseEntity.ok(user);
    }
}
