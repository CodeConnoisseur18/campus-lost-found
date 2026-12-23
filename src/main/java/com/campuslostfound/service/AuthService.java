package com.campuslostfound.service;
import com.campuslostfound.model.User;
import com.campuslostfound.model.UserRole;
import java.util.*;
public class AuthService {
    private List<User> users;
    public AuthService()
    {
        users=new ArrayList<>();
    }
    public void registerUser(User user)
    {
        for(User existingUser:users)
        {
            if(existingUser.getEmail().equalsIgnoreCase(user.getEmail()))
            {
                System.out.println("Email already registered!");
                return;
            }
        }
        users.add(user);
        System.out.println("Registration successful!");
    }
    public User login(String email,String passwordHash)
    {
        for(User user:users)
        {
            if(user.getEmail().equalsIgnoreCase(email) && user.getPasswordHash().equals(passwordHash))
            {
                return user;
            }
        }
        return null;
    }
}
