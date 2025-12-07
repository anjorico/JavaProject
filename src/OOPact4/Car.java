package OOPact4;

public class Car{

    private String brand;
    private String model;
    private int year;
    private int speed;

    Car(String brand, String model, int year, int speed){

        this.brand = brand;
        this.model = model;
        this.year = year;
        this.speed = speed;

    }

    int getSpeed(){
        this.speed = speed;

        return speed;
    }


    int accelerate(int increase){

        speed = speed + increase;

        return increase;
    }

    int brake(int decrease){

        if(decrease >= 0 )
        speed = speed - decrease;

        else{
            System.out.println("Error");
        }
        return decrease;
    }



    void displayStatus(){

        System.out.println("Brand: "+ brand +" | Model: "+ model + " | Year: "+ year + " |");
        System.out.println("Speed: "+ speed +" km/h...");
    }




}
