package practice;

import java.util.Scanner;
public class sumnum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

           int num;
           double sum = 0;
           double nume;

           System.out.print("How many numbers do you want to add? :");
           num = input.nextInt();

           for(int i = 1; i <= num; i++) {

               System.out.print("Enter number " + i + " : ");
               nume = input.nextDouble();

               sum += nume;
           }

           System.out.println("Total: "+ sum);

    }

}
