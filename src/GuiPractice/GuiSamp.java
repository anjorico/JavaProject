package GuiPractice;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GuiSamp {
    public static void main(String[] args){

        GuiSamp obj = new GuiSamp();

    }


    GuiSamp(){

        JFrame frame = new JFrame("OOP ACTIVITY ");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());


        JPanel panel = new JPanel();
        panel.setBackground(Color.green);

        JLabel label = new JLabel("Hi! Welcome to My Airbank ");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 50));

        JButton button = new JButton("Proceed to Transaction");






        panel.add(label);


        frame.add(panel);
        frame.add(button, BorderLayout.SOUTH);
        frame.setVisible(true);

    }


}
