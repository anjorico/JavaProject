package Enuman;

import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args){


        try {


            System.out.print("Enter direction: ");
            String input = JOptionPane.showInputDialog("Enter a direction: ");
            Direction dir = Direction.valueOf(input.toUpperCase());


            if (dir == Direction.NORTH)
                JOptionPane.showMessageDialog(null, "You are moving north");
            else if (dir == Direction.WEST)
                JOptionPane.showMessageDialog(null, "You are moving west");
            else if (dir == Direction.EAST)
                JOptionPane.showMessageDialog(null, "You are moving east");
            else if (dir == Direction.SOUTH)
                JOptionPane.showMessageDialog(null, "You are moving south");
            else
                JOptionPane.showMessageDialog(null, "Invalid input...", "Exit Warning", JOptionPane.WARNING_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid input...", "Exit Warning", JOptionPane.WARNING_MESSAGE);
        }




    }
}
