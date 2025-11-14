package com.youtube.bank.repository;

import com.youtube.bank.entity.User;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

//    userService object তৈরি	  Main থেকে call	                    যতবার তুমি object বানাও
//    userRepository              class loaad ্রথমবার load হলে	        একবারই
//    static block execute	      ক্লাস load হওয়ার সময়	                একবারই
//    userRepository object তৈরি	প্রতি বার new userRepository()	        যতবার বানাও

public  class  userRepository {
//    All the data related things are stored here
//    1. We will use collection becasue a bank has multiple customer which are needed to store
//    2. We use Set because we need to check that duplicate customers are not in the data which can only be achieved by Set
//    3. We need a model class by which i can store data in set
//    4. We make it static because by this we can access this at any time anywhere as this Set will store the user details.
//    5. As set is static and we need to input in set so best use is by static block which is used to initialize the static members of the class
//    6. Static block will be called only one time wherease constructor can be called multiple times when object is initiated
//    7. if Static block and constructor both are present then static block will be called first-> then constructor.
//      8. we need to initalize some users so that when the app is started we can get acces .

    private static Set<User> setUsers = new HashSet<>();
    static {


//        Static variable initialize করবে  -> Static block execute করবে


        User user1 = new User("admin" , "admin","017600", "admin", 5000.00);
        User user2 = new User("user2" , "user2","01560", "user", 6000.00);
        User user3 = new User("user3" , "user3","018600", "user", 7000.00);
        User user4 = new User("admin" , "admin","017600", "admin", 8000.00);
        setUsers.add(user1);
        setUsers.add(user2);
        setUsers.add(user3);
        setUsers.add(user4);
    }
    public  Set<User> printUsers()
    {
        return setUsers;

    }

    // we need to check that the input username and password is exist in set or not.
    //if exist then he can login.
    public User login(String username, String password)
    {
        List<User> finallist =   setUsers.stream()
                .filter(u -> (u.getUsername().equals(username)) && u.getPassword().equals(password))
                .collect(Collectors.toList());
        //System.out.println(finallist);
        if(!finallist.isEmpty())
        {
            //0th index because if ther is no dupplicate and find the  value in set we can allow the 0th index as only one.
            return finallist.get(0);
        }
        else{
            return null;
        }

    }



    public boolean addnewCustomerinRepo(String username, String password, String contact)
    {

        User newUserCreatedByAdmin = new User(username, password, contact, "user" , 5000.0);
        return setUsers.add(newUserCreatedByAdmin);
    }

    //    Check bank balance of selected user
    public Double checkBankBalance(String userId)
    {
        List<User> result =  setUsers.stream()
                .filter(userx  -> userx.getUsername().equals(userId))
                .toList();
        if(! result.isEmpty())
        {
            return result.get(0).getAccountbalance();
        }
        else {
            return null;
        }
    }

    //    User is valid or not
    public User validateuser(String userId)
    {
        List<User> result =  setUsers.stream()
                .filter(userx  -> userx.getUsername().equals(userId))
                .toList();
        //System.out.println(result);
        if(!(result.isEmpty()))
        {
            System.out.println(result.get(0));
            return result.get(0);

        }
        return null;
    }


    //boolean because we need to verify the result and send it to main. thenmain wil work on the boolean value
    public boolean transferamount(String userId, String payUserId, double amount)
    {
        boolean isdDebit = Debit(userId, amount);
        boolean isCredit = credit(payUserId, amount);
        return isdDebit && isCredit;
//        if both are true that means transaction happens properly  thats why we need to return true;
    }

    private boolean Debit(String userid, double amount)
    {
//       first we need to take the userid
        User user = validateuser(userid);

//        2nd we need to take the account balance to deduct as we send money to another account
        Double accountBalance = user.getAccountbalance();


        setUsers.remove(user);

//       now find the finalbalance which is updates balance after deduction
        Double finalBalance = accountBalance - amount;

//       now we need to update this balance to user and then add it in the set
        user.setAccountbalance(finalBalance);
        return setUsers.add(user);

    }

    //    boolean because we need to verify the result and send it to main. thenmain wil work on the boolean value
    private boolean credit(String userId, double amount)
    {
//       first we need to take the userid
        User user = validateuser(userId);

//        2nd we need to take the account balance to deduct as we send money to another account
        Double accountBalance = user.getAccountbalance();


        setUsers.remove(user);

//       now find the finalbalance which is updates balance after added in the paymentuserid
        Double finalBalance = accountBalance + amount;

//       now we need to update this balance to user and then add it in the set
        user.setAccountbalance(finalBalance);
        return setUsers.add(user);

    }


}