package baking;


public class Customer extends Thread{


    Bank account;
    double amount;



    public Customer(Bank account,double amount){

        this.account = account;
        this.amount = amount;

    }



    public void run(){

        account.withdraw(amount);

    }

}

