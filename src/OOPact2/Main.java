package OOPact2;

public class Main {
    public static void main(String[] args){


        BankAccount myaccount = new BankAccount(293373,1000);

        System.out.println("Initial balance: "+ myaccount.getBalance());
        myaccount.deposit(500);
        myaccount.withdraw(300);
        System.out.println("Final balance: "+ myaccount.getBalance());


    }
}
