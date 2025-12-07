package ShapeAreaCalculator;

public class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height){

        this.base = base;
        this.height = height;
    }

    String display(){

        return "Triangle,";
    }


    double getArea() {
        double area = (base * height) / 2;

        return area ;
    }
}
