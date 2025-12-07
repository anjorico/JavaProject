package practice;

import java.util.*;
public class storri {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int [] num = new int[5];

        for(int i = 0; i < num.length; i++){

            System.out.println("Enter a number: ");
            num[i] = input.nextInt();

        }

        Arrays.sort(num);

        System.out.println(Arrays.toString(num));






    }
}
