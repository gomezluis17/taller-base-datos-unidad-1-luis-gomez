package com.dannysystem.app.service;

import com.dannysystem.app.entity.User;
import com.dannysystem.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {
    @Autowired
    private UserRepository UserRepository;


    public List<User> getAll() {return  UserRepository. findAll();}


    public  User getById(Long id) {return UserRepository.findById(id).orElse(null);}


    public User save(User User) {return UserRepository.save(User);}

    public void delete(Long id) {UserRepository.deleteById(id);}

}
