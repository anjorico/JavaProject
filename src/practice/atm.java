package practice;

import java.util.Scanner;
public class atm {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double balance = 20000;
        String traii;
        double wraw;
        double depo;


        System.out.println("""
                How do you want to proceed?\s
                 Choose a number \s
                 1 - Check Account Balance\s
                 2 - Withdraw\s
                 3 - Deposit \s
                 4 - Exit""");
        System.out.print("NO. : ");
        int num = input.nextInt();

        if(num == 1){
            System.out.println("Your balance is: "+ balance);
        }
        else if(num == 2){
            System.out.print("How much do you want to withdraw?: ");
            wraw = input.nextDouble();
            balance = balance - wraw;

            System.out.println("You just withdraw "+ wraw + " from your account.");
            System.out.println();

            System.out.print("Would you like to check your balance? \n1 - Check Account Balance \n2 - Exit \nNO: ");
            int yesno = input.nextInt();

            if(yesno == 1){
                System.out.println("Your account now has a balance of: "+ balance);
            }
        }
        else if(num == 3){
            System.out.print("How much do you want to deposit?: ");
            depo = input.nextDouble();
            balance = depo + balance ;

            System.out.println("You just deposit "+ depo + " from your account.");
            System.out.println();

            System.out.print("Would you like to check your balance? \n1 - Check Account Balance \n2 - Exit \nNO: ");
            int yesno2 = input.nextInt();

            if(yesno2 == 1){
                System.out.println("Your account now has a balance of: "+ balance);
            }

        }




    }
}
