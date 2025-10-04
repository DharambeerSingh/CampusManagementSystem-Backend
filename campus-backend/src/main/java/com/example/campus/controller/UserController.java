package com.example.campus.controller;



import com.example.campus.model.User;
import com.example.campus.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://127.0.0.1:5500","http://localhost:5500"})

//@CrossOrigin(origins = "http://127.0.0.1:5500")
//@CrossOrigin(origins = "http://localhost:5500") // frontend origin (change if needed)
public class UserController {

    private final UserRepository repo;
    public UserController(UserRepository repo){ this.repo = repo; }

    @PostMapping("/users")
    public ResponseEntity<?> register(@RequestBody User u){
        if (repo.existsByEmail(u.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("message","Email already taken"));
        }
        // NOTE: For internship/demo we are storing plain password (you asked no hashing).
        User saved = repo.save(u);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        String email = body.get("email");
        String password = body.get("password");
        return repo.findByEmail(email)
                .map(user -> {
                    if (user.getPassword().equals(password)) {
                        return ResponseEntity.ok(user);
                    } else {
                        return ResponseEntity.status(401).body(Map.of("message","Invalid credentials"));
                    }
                })
                .orElse(ResponseEntity.status(404).body(Map.of("message","User not found")));
    }
}

