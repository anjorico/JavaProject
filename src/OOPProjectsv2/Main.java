package OOPProjectsv2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        AddressBook addbook = new AddressBook();
        String act = "";

        while (true){
            System.out.println("\n[A] Add Entry");
            System.out.println("[D] Delete Entry");
            System.out.println("[V] View All Entries");
            System.out.println("[U] Update Entry");
            System.out.println("[Q] Quit");
            System.out.print("Enter desired action: ");

            try{

              act = input.nextLine();
              System.out.println();

            } catch (Exception e) {
                System.out.println("ERROR");
            }

            if(act.equalsIgnoreCase("a"))
                addbook.addEntry();

            else if(act.equalsIgnoreCase("d"))
                addbook.delEntry();

            else if(act.equalsIgnoreCase("v"))
                addbook.viewEntries();

            else if(act.equalsIgnoreCase("u"))
                addbook.updateEntry();

            else if(act.equalsIgnoreCase("q")) {
                System.out.println("=====Program Ended.=====");
                System.exit(0);
            }

            else
                System.out.println("Unknown Command");






        }





    }
}


