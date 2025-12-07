package OOPact4;

public class Main4 {
    public static void main(String[] args){

        Car car = new Car("Toyota", "Vios",2020, 0);

        car.displayStatus();
        int dagdag = car.accelerate(40);
        System.out.println("Accelerating by "+ dagdag + " km/h...");
        System.out.println("Speed is now "+ car.getSpeed() + " km/h");
        int preno = car.brake(20);
        System.out.println("Braking by " + preno + " km/h...");
        System.out.println("Speed is now "+ car.getSpeed() + " km/h");

    }
}
