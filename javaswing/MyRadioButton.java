package javaswing;

import java.awt.*;
import javax.swing.*;

public class MyRadioButton extends JFrame{
    MyRadioButton(){
        JRadioButton b1 = new JRadioButton("male");
        add(b1);
        JRadioButton b2 = new JRadioButton("female");
        add(b2);
        JRadioButton b3 = new JRadioButton("other");
        add(b3);
        ButtonGroup bg = new ButtonGroup();
        bg.add(b1);
        bg.add(b2);
        bg.add(b3);

        setLayout(new FlowLayout());
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MyRadioButton();
    }
}
