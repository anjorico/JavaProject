package inheritance;

public class Child extends Person {

    String favfood;


    Child(String name, int age, int height){
        super(name, age, height);

    }

    Child(String name){
        super(name, 0, 0);

    }
    Child(){
        super("Unknown", 0, 0);

    }

    Child(String name, int age, int height, String favfood){
        super(name, age, height);

        this.favfood = favfood;


    }





    @Override
    void info() {
        super.info();
        System.out.println("I am a bit silly an I love to play");
        System.out.println("My favorite food is "+ favfood);
    }

    void info(int times) {

        System.out.println("I am a bit silly an I love to play "+ times +" a day");
    }





}
