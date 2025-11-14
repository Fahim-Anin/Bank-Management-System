package com.youtube.bank.main;

import com.youtube.bank.entity.User;
import com.youtube.bank.service.userService;

import java.util.Scanner;




public class Main {
    public final static Scanner scanner = new Scanner(System.in);
    static Main  main = new Main();
    static userService userservice = new userService();
    public static void main(String[] args) {

        Main  main = new Main();
        while(true)
        {
            System.out.println("Enter Your Username: ");
            String username = scanner.next();
            System.out.println("Enter Your password: ");
            String password = scanner.next();


            User user = userservice.loginfromservice(username, password);
            //System.out.println(user.getUsername());
            if(user.getRole().equals("admin")) {
                //System.out.println(user.getUsername());
                main.initAdmin();
            } else if (user.getRole().equals("user")) {
                main.initCustomer(user);
            } else {
                System.out.println("Login FAILED");
            }
        }
    }
    //        We have kept these two methods in admin because these two methods are UI actually taking input from user.
    private void initAdmin() {

        boolean flag = true;
//        flag die ami logged out state control kortesi..jate 1 bade onnogula press korle kaj kore r 1 dile logged out hoe jae
        while(flag)
        {System.out.println("1. Exit/logout");
            System.out.println("2. Create a customer account");
            int selectoption = scanner.nextInt();
            switch(selectoption)
            {
                case 1:
                    flag=false;
                    System.out.println("You have successfully logged out");
                    break;
                case 2:
                    main.addNewCustomerFromAdmin();
                    break;
                default:
                    System.out.println("wrong choice");
            }
        }
    }
    private void addNewCustomerFromAdmin()
    {
        System.out.println("Enter Your Username: ");
        String username = scanner.next();
        System.out.println("Enter Your password: ");
        String password = scanner.next();
        System.out.println("Enter Contact Number");
        String contact = scanner.next();

        boolean result = userservice.addnewCustomer(username,password,contact);
        if(result)
        {
            System.out.println("Customer is created");
            System.out.println(userservice.printFullset());
        }
        else{
            System.out.println("customer can not be created");
        }

    }

    public void initCustomer(User user) {
        boolean flag = true;
//        flag die ami logged out state control kortesi..jate 1 bade onnogula press korle kaj kore r 1 dile logged out hoe jae
        while(flag)
        {
            System.out.println("1. Exit/logout");
            System.out.println("2. Check bank balanace");
            System.out.println("3: Fund Transfer");

            int selectoption = scanner.nextInt();
            switch(selectoption)
            {
                case 1:
                    flag=false;
                    System.out.println("You have successfully logged out");
                    break;
                case 2:
                    Double balance = main.checkBankBalance(user.getUsername());
                    System.out.println(user.getUsername());
                    if(balance != null)
                    {
                        System.out.println("Your balance is: " +balance);
                    }
                    else{
                        System.out.println("Check your balance");
                    }
                    break;
                case 3:
                    main.fundTransfer(user);
                    break;

                default:
                    System.out.println("wrong choice");
            }
        }
    }

    private Double checkBankBalance(String userId)
    {
        //System.out.println(userId);
        return userservice.checkBankBalanceToMain(userId);

    }

    //fundtransfer to tonu
    private void fundTransfer(User userDetails)
    {
        System.out.println("Enter the payee account User id");
        String payeeAccountId = scanner.next();
        User user = getUser(payeeAccountId);
        //System.out.println(user);
        if(user !=null)
        {
            System.out.println("Your payee account is valid");
            System.out.println("Enter amount to transfer");
            Double amount = scanner.nextDouble();
            Double userRealAccountBalance = checkBankBalance(userDetails.getUsername());
            System.out.println(userRealAccountBalance);
            if(userRealAccountBalance >= amount)
            {
                boolean result = userservice.transfer(userDetails.getUsername() ,payeeAccountId, amount);
                if(result)
                {
                    System.out.println("Your amount transferred SUCCESSFULLY");

                }
                else{
                    System.out.println("Transaction failed");
                }
            }
            else{
                System.out.println("Your account balance is low: " + userRealAccountBalance);
            }
        }
        else{
            System.out.println("please enter a valid username");
        }
    }
    private User getUser(String UserId)
    {
        return userservice.getUser(UserId);

    }
}