package AninalSoundSimulator;

public class Main {
    public static void main(String[] args){


        Animal c = new Cat();
        Animal d = new Dog();
        Animal co = new Cow();


        Animal[] animalia = {c, d, co};

        for(Animal ayep : animalia){

            ayep.makeSound();

        }





    }

}
