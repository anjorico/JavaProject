package practice;

import java.util.Scanner;
public class Jedi {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        String trai;

        System.out.print("Enter Citizenship (C for CITIZEN of Endor; N for NOT: ");
        String citiz = input.nextLine();

        do {

            if (citiz.equalsIgnoreCase("C")) {
                System.out.print("Are you a RECOMMENDEE? ( Press R if YES ; N if NO: ");
                String recom = input.nextLine();

                if (recom.equalsIgnoreCase("N")) {
                    System.out.print("Enter your height (cm): ");
                    double height = input.nextDouble();

                    System.out.print("Enter your age: ");
                    double age = input.nextDouble();

                    input.nextLine();

                    if (height >= 200 && age >= 21 && age <= 25) {
                        System.out.println("Congratulations! you are accepted!");
                    }
                    else {
                        System.out.println("I'm sorry, you did not meet the requirements.... =<");
                    }
                }else if (recom.equalsIgnoreCase("R")) {
                    System.out.println("Congratulations! you are accepted!");
                }
            }else {
                System.out.println("I'm sorry, you did not meet the requirements.... =<");
            }

            System.out.println("Do you want to try again? (Press Y if yes ; N if no): ");
            trai = input.nextLine();
        }
        while(trai.equalsIgnoreCase("Y"));

        System.out.println("\n Program Ended...");


    }
}
