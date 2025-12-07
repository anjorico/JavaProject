package practice;

import java.util.Scanner;
public class taxx {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter hourly pay rate: ");
        double prate = input.nextDouble();


        System.out.print("Enter hours worked: ");
        double  hwork = input.nextDouble();

        System.out.println();

        double Grsspy = prate * hwork ;
        System.out.println("Your Grosspay is: "+ Grsspy);

        System.out.println();

        double wtax = 0;

        if(Grsspy <= 20000 ){
            wtax = 0.05;
            System.out.println("Withholding Tax is 5%");
        }
        else if(Grsspy <= 40000 ){
            wtax = 0.10;
            System.out.println("Withholding Tax  is 10%");
        }
        else if(Grsspy <= 100000 ){
            wtax = 0.12;
            System.out.println("Withholding Tax is 12%");
        }
        else {
            wtax = 0.15;
            System.out.println("Withholding Tax is 15%");
        }

        double taxex = Grsspy * wtax;

        double netpay = Grsspy - taxex;


        System.out.println("Withholding tax amount: " + taxex);
        System.out.println("Your netpay is : " + netpay);



    }
    }