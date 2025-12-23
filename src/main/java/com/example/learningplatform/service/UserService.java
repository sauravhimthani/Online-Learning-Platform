package com.example.learningplatform.service;

import com.example.learningplatform.model.User;
import com.example.learningplatform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Autowired
    public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if(user.getRole()==null || user.getRole().isEmpty()){
            user.setRole("STUDENT");
        }
        userRepository.save(user);
    }

    public User getUserByEmail(String email){
        return userRepository.findByEmail(email).orElse(null);
    }

    public List<User> findAllUsers(){
        return userRepository.findAll();
    }

    public User findUserById(long id){
        Optional<User>user=userRepository.findById(id);
        if(user.isPresent())
            return user.get();
        return null;
    }

    public void deleteUser(User user){
        userRepository.delete(user);
    }

    public long count(){
        return userRepository.count();
    }

    public void save(User user){
        userRepository.save(user);
    }

}
