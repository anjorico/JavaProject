package EmployeeSalarySystem;

public class Main {
    public static void main(String[] args){

        Employee nikki = new FullTimeEmployee("Nikki Bella");
        Employee john = new PartTimeEmployee("John Cena",50,3000);
        Employee randy = new PartTimeEmployee("Randy Orton",40,4000);
        Employee rhea = new FullTimeEmployee("Rhea Ripley");
        Employee L_A  = new FullTimeEmployee("L.A Knight");

        Employee[] wwe = {nikki, john, randy, rhea, L_A};

        for(Employee RTruth : wwe){

            RTruth.calculateSalary();

        }




    }


}
