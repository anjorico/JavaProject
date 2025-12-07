package InterfacePractice;

public class Manager implements Employee{

    String name;
    double baseSalary;
    double bonus;

    Manager(String name, double baseSalary, double bonus){

        this.name = name;
        this.baseSalary = baseSalary;
        this.bonus = bonus;

    }




    @Override
    public String getname() {

        return name;
    }

    @Override
    public double getSalary() {
        double salary = baseSalary + bonus;

        return salary;
    }


    @Override
    public String getPosition() {

        String position = "Manager";

     return position;
    }

}
