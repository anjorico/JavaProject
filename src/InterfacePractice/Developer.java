package InterfacePractice;

public class Developer implements Employee{

    String name;
    double baseSalary;

    Developer(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;

    }

    @Override
    public String getname() {

      return name;
    }

    @Override
    public double getSalary() {


        return baseSalary;
    }


    @Override
    public String getPosition() {

        String position = "Developer";

        return position ;

    }


}



