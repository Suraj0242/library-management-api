package com.example.libraryManagement.controller;

import com.example.libraryManagement.entity.User;
import com.example.libraryManagement.exception.UserNotFoundException;
import com.example.libraryManagement.service.UserService;
import org.apache.catalina.LifecycleState;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService ;

    public  UserController (UserService userService){
        this.userService  = userService;
    }


    @PostMapping
    public User addUser (@RequestBody User user){
        return userService.addUser(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(()->new UserNotFoundException("User with id: "+ id + " not found"));
    }
@GetMapping
public ResponseEntity<List <User>> getUsers(){
    List<User >users = userService.getAllUsers();
        return ResponseEntity.ok(users);
}
    @DeleteMapping("/{id}")
    public  void deleteUserById(@PathVariable int id ){
        userService.deleteUserById(id);
    }


}
