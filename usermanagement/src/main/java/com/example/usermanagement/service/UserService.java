package com.example.usermanagement.service;
import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.usermanagement.model.User;
import com.example.usermanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Add User
    public User saveUser(User user) {
    	if(userRepository.existsByEmail(user.getEmail())) {
    		throw new ResponseStatusException(
    				HttpStatus.BAD_REQUEST,"Email already exists"
    				);	
    	}
    	user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // View All Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // View User By ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User not found"));
    }
    public User updateUser(Long id, User newUser) {

        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User not found"));

        userRepository.findByEmail(newUser.getEmail())
            .ifPresent(user -> {
                if (!user.getId().equals(id)) {
                    throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Email already exists"
                    );
                }
            });

        existingUser.setName(newUser.getName());
        existingUser.setEmail(newUser.getEmail());

        if (newUser.getPassword() != null &&
            !newUser.getPassword().isEmpty()) {
            existingUser.setPassword(
                passwordEncoder.encode(newUser.getPassword()));
        }

        return userRepository.save(existingUser);
    }

    // Delete User
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User not found"));

        userRepository.delete(user);
    }
    
    public boolean login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return false;
        }
    
        System.out.println("Login user found");
        boolean matched = passwordEncoder.matches(password, user.getPassword());
        System.out.println("Password matched: " + matched);
        return matched;
    }
        public User getUserByEmail(String email) {
            return userRepository.findByEmail(email).orElse(null);
        }
        
    }


        

       


        	
        



    

	



