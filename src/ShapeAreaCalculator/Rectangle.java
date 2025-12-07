package ShapeAreaCalculator;

public class Rectangle extends Shape{

    double width;
    double height;

    Rectangle(double width, double height){

        this.width = width;
        this.height = height;
    }

    String display() {

        return "Rectangle,";

    }

    double getArea() {
        double area = width * height;

        return area;
    }
}
