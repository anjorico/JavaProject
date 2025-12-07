package GUI;

import java.sql.SQLOutput;
import java.util.Scanner;
public class APP {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        double balance = 20000;
        double transaction;

        System.out.printf("Initial Balance: Php %,.2f\n", balance);
        System.out.println();

        while(true){

            System.out.println();
            System.out.print("===TRANSACTION OPTIONS===" +
                    "\nPositive No.= DEPOSIT | Negative No. = WITHDRAW" +
                    "\n0 = END THE PROGRAM" +
                    "\nEnter Transaction => ");
            transaction = input.nextDouble();
            input.nextLine();

            if(transaction == 0) {
                System.out.println("Program Ended");
                break;
            }
            else if(transaction > 0 ) {
                balance += transaction;
                System.out.printf("Amount deposited: Php %,.2f\n", transaction);
            }
            else{

                if(balance + transaction < 0){
                    System.out.println("INSUFFICIENT FUNDS!");
                }
                else{
                    balance += transaction;
                    System.out.printf("Withdrew: Php %,.2f\n", transaction);
                }

            }


            System.out.printf("Current Balance: Php %,.2f\n", balance);

        }

        System.out.printf("Final Balance: Php %,.2f\n", balance);
        input.close();










    }


}
