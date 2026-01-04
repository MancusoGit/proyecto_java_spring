package com.mancusoftware.apiPrueba.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mancusoftware.apiPrueba.entities.User;
import com.mancusoftware.apiPrueba.repository.IUserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private IUserRepository userRepository;

    @GetMapping
    public List<User> getAllUsers() {
        return (List<User>) userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found."));
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @PutMapping("/{id}") 
    public String updateUser(@PathVariable Long id, @RequestBody User detailsUser) {
        User userRequested = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found."));

        userRequested.setEdad(detailsUser.getEdad());
        userRequested.setNombreApellido(detailsUser.getNombreApellido());
        userRequested.setEmail(detailsUser.getEmail());

        userRepository.save(userRequested);
         
        return "User with id " + id + " updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        User userRequested = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found."));

        userRepository.delete(userRequested);
        
        return "User with id " + id + " deleted successfully!";
    }

    

}
