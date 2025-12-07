package InterfacePractice;

public class Main {
    public static void main(String[] args){

        Employee employee = new Manager("Carlos",50000, 5000);
        Employee e1 = new Developer("Anna", 30000 );
        Employee e2= new Intern("Miguel", 8000);

        Employee[] employs = {employee, e1, e2};


        for(int i = 0; i < employs.length; i++){

          System.out.println("Name: " + employs[i].getname());
          System.out.println("Position: " + employs[i].getPosition());
          System.out.println("Salary: " + employs[i].getSalary());
          System.out.println();


        }


    }
}
