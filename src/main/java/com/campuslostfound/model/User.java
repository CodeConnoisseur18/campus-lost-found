package com.campuslostfound.model;

public class User {
    private String userID;
    private String name;
    private String email;
    private String passwordHash;
    private UserRole role;
    public User(String userID,String name,String email,String passwordHash,UserRole role)
    {
        this.userID=userID;
        this.name=name;
        this.email=email;
        this.passwordHash=passwordHash;
        this.role=role;
    }
    public String getUserId()
    {
        return userID;
    }
    public String getName()
    {
        return name;
    }
    public String getEmail()
    {
        return email;
    }
    public UserRole getRole()
    {
        return getRole;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setEmail(String email)
    {
        this.email=email;
    }
    public void setPasswordHash(String passwordHash)
    {
        this.passwordHash=passwordHash;
    }
    @Override
    public String toString()
    {
        return "User{"+", userID='"+userID+'\''+", name='"+name+'\''+", email='"+email+'\''+", role="+role+'}';
    }
}
