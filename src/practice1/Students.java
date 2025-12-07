package practice1;

 public class Students {

    private String name;
    private String course;
    private int age;
    private int idno;
    final String univ = "PSU";

    Students(String name, String course, int age, int idno){
        this.name = name;
        this.age = age;
        this.course = course;
        this.idno = idno;

    }

    //GETTERS(Read only)

     void getname(){
         System.out.println(name);
     }

     void getage(){
         System.out.println(age);
     }

     void getcourse(){
         System.out.println(course);
     }

     void getidno(){
         System.out.println(idno);
     }


     // SETTERS

     void Setname(String name){
        this.name = name;
     }

     void Setage(int age){
         this.age = age;
     }

     void Setcourse(String course){
         this.course = course;
     }

     void Setidno(int idno){
         this.idno = idno;
     }

     //METHODOS

    void greet(){

        System.out.println(name + ": Hi! How are you doin'? \nI am "+ age +" years old. \nI am a "+ course + " student at "+ univ +". \nMy student ID number is "+idno);

     }









}
