package inheritanceActivity;

public class Person {

    private String name;
    private int age;
    private String city;

    void SetName(String name){

        this.name = name;
    }

    void GetName(){
        System.out.println("Name: "+ name);
    }

    void SetAge(int age){

        this.age = age;
    }

    void GetAge(){
        System.out.println("Age: "+ age);
    }

    void SetCity(String city){

        this.city = city;
    }

    void GetCity(){
        System.out.println("City: "+ city);
    }






}
