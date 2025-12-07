package EmployeeSalarySystem;

public class PartTimeEmployee extends Employee{

    PartTimeEmployee(String name, int hours, double rate){
        this.name = name;
        this.hours = hours;
        this.rate = rate;

    }

    void calculateSalary() {

        double salary = hours * rate;
        System.out.println(name + ", your montly is salary is Php" + salary);
    }


}
