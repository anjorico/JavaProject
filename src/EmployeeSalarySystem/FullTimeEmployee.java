package EmployeeSalarySystem;

public class FullTimeEmployee extends Employee{


    FullTimeEmployee(String name){
        this.name = name;
    }


    void calculateSalary() {
        System.out.println(name + ", your montly is salary is Php10000. ");
    }
}


