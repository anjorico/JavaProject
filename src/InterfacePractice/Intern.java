package InterfacePractice;

public class Intern implements Employee{

    String name;
    double allowance;

    Intern(String name, double allowance){
        this.name = name;
        this.allowance = allowance;


    }


    @Override
    public String getname() {


        return name;
    }

    @Override
    public double getSalary() {

        return allowance;
    }


    @Override
    public String getPosition() {

        String position = "Intern";

        return position;

    }
}
