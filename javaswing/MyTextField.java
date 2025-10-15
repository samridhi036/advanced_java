package javaswing;

import java.awt.*;
import  javax.swing.*;

public class MyTextField extends JFrame{
    MyTextField(){
        JTextField txt = new JTextField(20);
        JLabel lbl = new JLabel("Write Your Name:");
        add(lbl);
        add(txt);
        setLayout(new FlowLayout());
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MyTextField();
    }
}
