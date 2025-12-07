package practice1;

public class Main {
    public static void main(String[] args){

        Students s = new Students("Steve", "BSIT", 19, 974);
        Students g = new Students("Alej", "BSComSci", 20, 619);


        s.Setname("Anjo");
        s.Setage(19);
        s.Setcourse("BSIT");
        s.Setidno(974);

        s.greet();
        System.out.println();
        g.greet();






    }
}
