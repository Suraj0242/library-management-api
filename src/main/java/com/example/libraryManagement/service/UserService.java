package com.example.libraryManagement.service;

import com.example.libraryManagement.entity.User;
import com.example.libraryManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private List<User> users;

    public  UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

//    public UserService(){
//
//    }

    //services or functionality
public User addUser(User user){
return  userRepository.save(user);
}

public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
}

public  void deleteUserById(long id ){
         userRepository.deleteById(id);
}



    public List<User> getAllUsers() {
        return  userRepository.findAll();
    }
}
