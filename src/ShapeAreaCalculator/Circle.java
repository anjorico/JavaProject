package ShapeAreaCalculator;

public class Circle extends Shape{

    double radius;

    Circle(double radius){

        this.radius = radius;
    }

    String display(){

        return "Circle,";
    }

    double getArea() {

        return Math.PI * Math.pow(radius, 2);
    }
}
