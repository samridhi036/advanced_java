package javaswing;

import javax.swing.*;
import java.awt.*;

public class GridLayoutDemo {
    JFrame f;
    JLabel l1,l2;
    JTextField t1;
    JPasswordField p1;
    JButton b1,b2;

    GridLayoutDemo(){
        f = new JFrame("Grid Layout");
        f.setSize(400,400);
        f.setLayout(new GridLayout(3,2,15,15));
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        l1 = new JLabel("Username");
        l2 = new JLabel("Password");
        t1 = new JTextField();
        p1 = new JPasswordField();
        b1 = new JButton("OK!");
        b2 = new JButton("cancel");

        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(p1);
        f.add(b1);
        f.add(b2);

        f.setVisible(true);
    }

    public static void main(String[] args) {

        new GridLayoutDemo();
    }
}
