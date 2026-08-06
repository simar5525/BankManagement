package baking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        Bank account = new Bank(
                "Simar",
                "SBI",
                "123456789",
                5000,
                1234
        );


        while(true){

            System.out.println("\n===== SBI BANK SYSTEM =====");

            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Update ATM PIN");
            System.out.println("5. Customer Details");
            System.out.println("6. Multithreading Demo");
            System.out.println("7. Exit");


            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();


            switch(choice){

                case 1:

                    System.out.print("Enter Amount : ");
                    double amount = sc.nextDouble();

                    account.withdraw(amount);

                    break;


                case 2:

                    System.out.print("Enter Deposit Amount : ");
                    double deposit = sc.nextDouble();

                    account.deposit(deposit);

                    break;


                case 3:

                    account.checkBalance();

                    break;


                case 4:

                    account.updateATMpin();

                    break;


                case 5:

                    account.userDetails();

                    break;


                case 6:

                    Customer c1 = new Customer(account,3000);
                    Customer c2 = new Customer(account,3000);


                    c1.setName("Customer 1");
                    c2.setName("Customer 2");


                    c1.start();
                    c2.start();

                    break;


                case 7:

                    System.out.println("Thank You!");
                    System.exit(0);


                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}