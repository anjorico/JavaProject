package ShapeAreaCalculator;

public class Main {
    public static void main(String[] args){

        Circle cir = new Circle(5);
        Rectangle rec = new Rectangle(4,3);
        Triangle tri = new Triangle(6,2);

        Shape[] shapee = {cir, rec, tri};

        for(Shape sheeshh: shapee){

            System.out.println("Shape: "+ sheeshh.display() + " Area: " + sheeshh.getArea());

        }






    }
}
