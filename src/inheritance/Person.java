package inheritance;

public class Person {
    String name;
    int age;
    int height;

    Person(String name, int age, int height){

        this.name = name;
        this.age = age;
        this.height = height;

    }

    //METHODS
    void info(){

        System.out.println("Hi! my name is "+ name);
        System.out.println("I am "+ age +" years old");
        System.out.println("I am "+ height + "cm tall");


    }

    void info(String name, int age){

        System.out.println("Hi! my name is "+ name);
        System.out.println("I am "+ age +" years old");
        System.out.println("I am "+ height + "cm tall");


    }





}
