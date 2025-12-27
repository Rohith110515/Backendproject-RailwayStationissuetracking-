package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController
{
    private UserService service;
    
    public UserController(UserService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<User>createUser(@RequestBody User user){
    try{
       User saved=service.createUser(user);
       return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    catch(Exception e){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}
    @GetMapping
    public ResponseEntity<List<User>>getAllUsers()
    {
        return ResponseEntity.ok(service.getAllUsers());
    }
    @GetMapping("/{userId:\\d+}")
    public ResponseEntity<User> getByUserId(@PathVariable Long userId) {

        User user = service.getByUserId(userId);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }
    @PutMapping("/{userId:\\d+}")
    public ResponseEntity<User> updateUser(@PathVariable Long userId,@RequestBody User user)
    {
       User updatedUser=service.updateUser(userId,user);
       return ResponseEntity.ok(updatedUser);
    }
   @GetMapping("/page/{page}/{size}")
   public ResponseEntity <Page<User>>getUserByPage(@PathVariable int page,@PathVariable int size)
   {
       return ResponseEntity.ok(service.getUserByPage(page, size));
   }
   @GetMapping("/role/{role}")
public ResponseEntity<?> getUsersByRole(@PathVariable String role) {

    List<User> users = service.getUsersByRole(role);

    if (users == null || users.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No users found with role: " + role);
    }

    return ResponseEntity.ok(users);
}
@GetMapping("/email/{email}")
public ResponseEntity<?> getUserByEmail(@PathVariable String email) {

    User user = service.getUserByEmail(email);

    if (user == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with email: " + email);
    }

    return ResponseEntity.ok(user);
}

}
