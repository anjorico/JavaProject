package ArrayListTest;

public class Wrestlers {

    String name;
    String catchPhrase;

    Wrestlers(String name, String catchPhrase){

        this.name = name;
        this.catchPhrase = catchPhrase;

    }

    Wrestlers(String name){
        this.name = name;
    }


    void displayInfo(){

        System.out.println(name + ": " + catchPhrase);

    }

}
