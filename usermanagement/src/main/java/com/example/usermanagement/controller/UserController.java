package com.example.usermanagement.controller;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.usermanagement.model.User;
import com.example.usermanagement.service.UserService;
import java.util.Map;

@RestController
@RequestMapping("/users")


   public class  UserController{

     private final UserService userService;

     public UserController(UserService userService) {
	this.userService=userService;
}
	  
    
    @PostMapping
    	public User addUser(@RequestBody User user) {

        System.out.println("Before Save: " + user.getPassword());

        User savedUser = userService.saveUser(user);

        System.out.println("After Save: " + savedUser.getPassword());

        return savedUser;
    }
    

    // View All Users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get User By ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
        
    }
    
 // Update User
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @RequestBody User user) {
        
        return userService.updateUser(id,user);
    }
    // Delete User
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
    


     @PostMapping("/login")
     public Map<String, Object> login(@RequestBody Map<String, String> request) {

    String email = request.get("email");
    String password = request.get("password");

    boolean success = userService.login(email, password);

    if (success) {
        User user = userService.getUserByEmail(email);

        return Map.of(
            "message", "Login successful",
            "name", user.getName(),
            "email", user.getEmail()
        );
    }

    return Map.of("message", "Invalid email or password");
}
}


