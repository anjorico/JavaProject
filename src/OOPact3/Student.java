package OOPact3;

 class Student {

     private String name;
     private int grade;
     private String section;

     Student(String name, int grade, String section){

         this.name = name;
         this.grade = grade;
         this.section = section;

     }

     void displayInfo(){

         System.out.println("Student Name: " + name);
         System.out.println("Grade: " + grade);
         System.out.println("Section: "+ section);

     }

}
