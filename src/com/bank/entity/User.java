package com.youtube.bank.entity;

import java.util.Objects;

public class User {
    private String username;
    private String password;
    private String contactnumber;
    private String role;
    private Double accountbalance;


    //    User newUserCreatedByAdmin = new User(username, password, contact, "user" , 5000.0);
//    This is created when new user is added as a customer and this constructor is called
    public User(String password, String username, String contactnumber, String role, Double accountbalance) {
        this.password = password;
        this.username = username;
        this.contactnumber = contactnumber;
        this.role = role;
        this.accountbalance = accountbalance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getContactnumber() {
        return contactnumber;
    }

    public void setContactnumber(String contactnumber) {
        this.contactnumber = contactnumber;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Double getAccountbalance() {
        return accountbalance;
    }

    public void setAccountbalance(Double accountbalance) {
        this.accountbalance = accountbalance;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", contactnumber='" + contactnumber + '\'' +
                ", role='" + role + '\'' +
                ", accountbalance=" + accountbalance +
                '}';
    }
//    Why this equals method not in userRepository but in User.java?,



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username) && Objects.equals(password, user.password) && Objects.equals(contactnumber, user.contactnumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, password, contactnumber, role, accountbalance);
    }
}