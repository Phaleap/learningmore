package com.leap.taskmanagement.controller;

import com.leap.taskmanagement.entity.User;
import com.leap.taskmanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    //Get /users
    @GetMapping
    public List<User> getAll() {
        return service.getAllUsers();
    }

    //GET /users/{id}
    @GetMapping("/users")
    public User getById(@PathVariable Integer id) {
        return service.getUserById(id);
    }

    //POST
    @PostMapping
    public User create(@RequestBody User user) {
        return service.createUser(user);
    }

    //PUT
    @PutMapping("/{id}")
    public User update(@PathVariable Integer id, @Valid @RequestBody User user) {
        return service.updateUser(id, user);
    }

    //Delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteUser(id);
    }
}

