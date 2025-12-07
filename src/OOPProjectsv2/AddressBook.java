package OOPProjectsv2;
import java.util.Scanner;
public class AddressBook {

    private int top = 0;
    private static final int MaxEntries = 100;

    private AddressBookEntry[] list;

    AddressBook(){
        list = new AddressBookEntry[MaxEntries];
    }

    void viewEntries(){

        for(int index = 0; index < top; index++){
            System.out.println((index + 1) + " Name: " + list[index].getName());
            System.out.println("Sex: " + list[index].getSex());
            System.out.println("Age: " + list[index].getAge());
            System.out.println("Address: " + list[index].getAddress());

            System.out.println("Birth Date: " + list[index].getBirthDate());
            System.out.println("Civil Status: " + list[index].getCivilStatus());
            System.out.println("Email: " + list[index].getEmailAddress());
            System.out.println("Phone No: " + list[index].getPhoneNo());

            System.out.println("Course: " + list[index].getCourse());
            System.out.println("Block: " + list[index].getBlock());
            System.out.println("ID No: " + list[index].getIdNo());
            System.out.println("Parent Phone No: " + list[index].getParentCPNo());
            System.out.println();


        }

    }


    void addEntry(){

        Scanner input = new Scanner(System.in);
        String name = "";
        String sex = "";
        int age = 0;
        String address = "";

        String birthDate = "";
        String civilStatus = "";
        String email = "";
        String phoneNo = "";

        String course = "";
        String block = "";
        String idNo = "";
        String parentCPNo = "";


        if(top == MaxEntries){
            System.out.println("Address Book is full...");
            return;
        }

        try{
            System.out.print("Name: ");
            name = input.nextLine();
            System.out.print("Sex: ");
            sex = input.nextLine();
            System.out.print("Age: ");
            age = input.nextInt();
            input.nextLine();
            System.out.print("Address: ");
            address = input.nextLine();

            System.out.print("Birth Date: ");
            birthDate = input.nextLine();
            System.out.print("Civil Status: ");
            civilStatus = input.nextLine();
            System.out.print("Email: ");
            email = input.nextLine();
            System.out.print("Phone No: ");
            phoneNo = input.nextLine();

            System.out.print("Course: ");
            course = input.nextLine();
            System.out.print("Block: ");
            block = input.nextLine();
            System.out.print("ID No: ");
            idNo = input.nextLine();
            System.out.print("Parent Contact No: ");
            parentCPNo = input.nextLine();

        }catch (Exception e){
            System.out.println(e);
            System.exit(0);
        }

        AddressBookEntry entry = new AddressBookEntry(name, address, sex, age,
                                                     birthDate, civilStatus, email, phoneNo,
                                                     course, block, idNo, parentCPNo);
        list[top] = entry;
        top++;
    }

    void delEntry(){

        Scanner input = new Scanner(System.in);

        int index = 0;

        if(top == 0){
            System.out.println("Address Book is empty...");
            return;
        }

        try{
            viewEntries();

            System.out.print("\nEnter entry no: ");
            index = input.nextInt()-1;
            input.nextLine();
        } catch (Exception e){}

            if(index < 0 || index >= top){
                System.out.println("Index out of bounds...");
                return;
            }
            else{
                for(int i = index; i < top; i++){
                    list[i] = list[i + 1];

                }
                list[top] = null;
                top--;
            }


    }



    void updateEntry(){

        Scanner input = new Scanner(System.in);

        int index = 0;
        String name = "";
        String sex = "";
        int age = 0;
        String address = "";

        String birthDate = "";
        String civilStatus = "";
        String email = "";
        String phoneNo = "";

        String course = "";
        String block = "";
        String idNo = "";
        String parentCPNo = "";

        try{

            System.out.print("Entry no: ");
            index = input.nextInt()-1;
            input.nextLine();

            System.out.print("Name: ");
            name = input.nextLine();
            System.out.print("Sex: ");
            sex = input.nextLine();
            System.out.print("Age: ");
            age = input.nextInt();
            input.nextLine();
            System.out.print("Address: ");
            address = input.nextLine();

            System.out.print("Birth Date: ");
            birthDate = input.nextLine();
            System.out.print("Civil Status: ");
            civilStatus = input.nextLine();
            System.out.print("Email: ");
            email = input.nextLine();
            System.out.print("Phone No: ");
            phoneNo = input.nextLine();

            System.out.print("Course: ");
            course = input.nextLine();
            System.out.print("Block: ");
            block = input.nextLine();
            System.out.print("ID No: ");
            idNo = input.nextLine();
            System.out.print("Parent Contact No: ");
            idNo = input.nextLine();



        } catch (Exception e) {
            System.out.println(e);
            System.exit(0);
        }

        AddressBookEntry entry = new AddressBookEntry(name, address, sex, age,
                                     birthDate, civilStatus, email, phoneNo,
                                     course, block, idNo, parentCPNo);

        list[index] = entry;




    }



}
