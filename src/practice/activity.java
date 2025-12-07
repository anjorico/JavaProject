package practice;

import java.util.Scanner;
public class activity {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        String again;



        do {

            System.out.print("Enter a number: ");
            double num = input.nextDouble();

            if (num % 2 == 0) {
                System.out.printf("%.2f is an even number.%n", num);
            } else {
                System.out.printf ("%.2f is an odd number.%n", num);
            }

            input.nextLine();

            System.out.println();

            System.out.println("Wanna try again? \nPress Y if YES ; N if NO: ");
            again = input.nextLine();

        }

        while(again.equalsIgnoreCase("Y"));

        System.out.println("Thank You!!!!");


    }
}
