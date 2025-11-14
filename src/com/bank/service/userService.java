package com.youtube.bank.service;

//package com.youtube.bank.repository.userRepository;

import com.youtube.bank.entity.User;
import com.youtube.bank.repository.userRepository;

import java.util.Set;

public class userService {
    private userRepository userrepo = new userRepository();


    public void  printUsers()
    {
        userrepo.printUsers();
    }
    public User loginfromservice(String username, String password)
    {
        return userrepo.login(username, password);

    }

    public boolean addnewCustomer(String username, String password, String contact)
    {
        return userrepo.addnewCustomerinRepo(username, password, contact);
    }

    public Set<User> printFullset()
    {
        return userrepo.printUsers();
    }

    public Double checkBankBalanceToMain(String userId)
    {
        return userrepo.checkBankBalance(userId);
    }

    public User getUser(String userId)
    {
        //System.out.println(userrepo.validateuser(userId));
        return userrepo.validateuser(userId);


    }
    public boolean transfer(String userId, String payuserid, double amount)
    {
        return userrepo.transferamount(userId, payuserid, amount);
    }
}