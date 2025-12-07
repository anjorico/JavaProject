package StudentGradeCalculator;

public class Student {

    private String name;
    private double prelim, midterm, finals;

    Student(String name, double prelim, double midterm, double finals ){

        this.name = name;
        this.prelim = prelim;
        this.midterm = midterm;
        this.finals = finals;
    }

    void getAverage(){

        double average = (prelim + midterm + finals) / 3;
        System.out.println("The average/final grade of "+ name +" is " + average);

    }

    void displayStudInfo(){


        System.out.println("==========================================");
        System.out.println("Student Name: " + name);
        System.out.println("Semestral Grades: ");
        System.out.println("Prelim: " + prelim);
        System.out.println("Midterm: " + midterm);
        System.out.println("Finals: " + finals);
        System.out.println("==========================================");

    }


}
