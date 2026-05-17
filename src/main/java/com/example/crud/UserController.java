package com.example.crud;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User savedUser = userRepo.save(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PostMapping("/bulk")
    public List<User> createUsers(@RequestBody List<User> users) {
        return userRepo.saveAll(users);
    }

    
    @GetMapping
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {

        return userRepo.findById(id)
                .map(user -> new ResponseEntity<>(user, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return userRepo.save(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        if (!userRepo.existsById(id)) {
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }

        userRepo.deleteById(id);

        return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
    }
    
    @PatchMapping("/{id}")
    public User patchUser(@PathVariable Long id, @RequestBody User userUpdates) {
        return userRepo.findById(id).map(existingUser -> {

            if (userUpdates.getName() != null)
                existingUser.setName(userUpdates.getName());

            if (userUpdates.getEmail() != null)
                existingUser.setEmail(userUpdates.getEmail());

            if (userUpdates.getAge() != null)
                existingUser.setAge(userUpdates.getAge());

            if (userUpdates.getAddress() != null)
                existingUser.setAddress(userUpdates.getAddress());

            if (userUpdates.getPhoneNumber() != null)
                existingUser.setPhoneNumber(userUpdates.getPhoneNumber());

            return userRepo.save(existingUser);

        }).orElse(null);
    }

}
