package inheritance;

public class Main {
    public static void main(String[] args) {

        Person p = new Person("Anjo", 19, 170);
        Child c = new Child("Buddy", 3, 120, "ChickenJoy");
        Person j = new Person("Mike", 20, 172);



        p.info("Jason", 17);
        System.out.println();
        c.info();
        System.out.println();
        c.info(3);
        System.out.println();
        c.info(3);


    }
}
