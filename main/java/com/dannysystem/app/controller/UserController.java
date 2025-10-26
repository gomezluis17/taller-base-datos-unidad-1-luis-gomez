package com.dannysystem.app.controller;

import com.dannysystem.app.entity.User;
import com.dannysystem.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService UserService;

    @GetMapping

    public List<User> getAll() {
        return UserService.getAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return UserService.getById(id);
    }

    @PostMapping
    public User save(@RequestBody User user) {
        return UserService.save(user);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        UserService.delete(id);

    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User User) {
        return UserService.save(User);
    }
}
