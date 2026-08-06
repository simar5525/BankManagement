package baking;

import java.util.Random;
import java.util.Scanner;


public class Bank {


    private String name;
    private String bankName;
    private String accountNumber;
    private double balance;
    private int atmPin;


    Scanner scanner = new Scanner(System.in);
    Random random = new Random();



    public Bank(String name, String bankName,
                       String accountNumber,
                       double balance,
                       int atmPin) {


        this.name = name;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.atmPin = atmPin;

    }



    synchronized public void withdraw(double amount){


        System.out.println(Thread.currentThread().getName()
                +" trying to withdraw ₹"+amount);


        if(amount <= balance && amount > 0){


            balance -= amount;


            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance : ₹"+balance);


        }
        else{

            System.out.println("Insufficient Balance");

        }

    }



    public void deposit(double amount){


        if(amount > 0){


            balance += amount;


            System.out.println("Deposit Successful");
            System.out.println("Current Balance : ₹"+balance);

        }

        else{

            System.out.println("Invalid Amount");

        }

    }



    public void checkBalance(){

        System.out.println("Available Balance : ₹"+balance);

    }



    public void updateATMpin(){


        int otp = random.nextInt(9000)+1000;


        System.out.println("Your OTP : "+otp);


        System.out.print("Enter OTP : ");

        int userOTP = scanner.nextInt();



        if(userOTP == otp){


            System.out.print("Enter New ATM PIN : ");

            atmPin = scanner.nextInt();


            System.out.println("ATM PIN Updated Successfully");


        }

        else{

            System.out.println("Invalid OTP");

        }

    }



    public void userDetails(){


        System.out.println("----- Customer Details -----");

        System.out.println("Name : "+name);
        System.out.println("Bank : "+bankName);
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Balance : ₹"+balance);


    }

}