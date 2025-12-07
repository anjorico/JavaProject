package OOPact2;

public class BankAccount {

    private double accountNumber;
    private double balance;

    BankAccount(double accountNumber,double balance){
        this.accountNumber = accountNumber;

        if(balance >= 0 ){
            this.balance = balance;
        }
        else {
            this.balance = 0;
            System.out.println("Initial balance cannot be set to negative...");
        }
    }

   double getBalance(){

        return balance;

    }



   void deposit(double amount){

        if(amount > 0){
            balance = balance + amount;

            System.out.println("Deposited: "+ amount);
        }
        else{
            System.out.println("Error");
        }


    }

   void withdraw(double amount) {

        if (amount > 0) {
           balance = balance - amount;

            System.out.println("Withdrew: "+ amount);
        }
        else {
            System.out.println("Error");
        }
    }






}

