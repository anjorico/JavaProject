package ArrayListTest;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){


        /*ArrayList
        ArrayList<String> wrestlers = new ArrayList<String>();

        wrestlers.add("John Cena");
        wrestlers.add("Roman Reigns");
        wrestlers.add("Cody Rhodes");
        wrestlers.add("CM Punk");
        wrestlers.add("Jey Uso");


        wrestlers.add(0, "The Undertaker");
        wrestlers.set(5, "Jimmy Uso");
        System.out.println(wrestlers);


        for(int i = wrestlers.size() - 1; i > 0 ; i--){

            System.out.println(wrestlers.get(i));

        }


         */


        ArrayList<Wrestlers> wrestlers = new ArrayList<>();


        wrestlers.add(new Wrestlers("John Cena", "You can't see me"));
        wrestlers.add(new Wrestlers("The Rock", "Can you smell what the rock is cooking?!"));
        wrestlers.add(new Wrestlers("The Miz", "I am awesooooooomeee!!"));

        for(Wrestlers w: wrestlers){
            w.displayInfo();
        }












        /*Array of objects

        Wrestlers[] wrestlers = new Wrestlers[3];

        wrestlers[0] = new Wrestlers("John Cena", "You can't see me!!!");
        wrestlers[1] = new Wrestlers("The Rock", "Can you smell what the rock is cooking?!");
        wrestlers[2] = new Wrestlers("The Miz", "I am awesooooooomeee!!");

        for(int i = 0; i < wrestlers.length; i++){

            wrestlers[i].displayInfo();

        }
         */







    }





}
