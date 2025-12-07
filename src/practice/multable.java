package practice;

import java.util.Scanner;
public class multable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num;
        int prod = 0;

        System.out.print("Enter a number: ");
        num = input.nextInt();

        for(int i=1 ; i <= 10; i++){

            prod = num * i;

            System.out.println(num + " x " + i + " =  "+prod);



        }




    }
}
