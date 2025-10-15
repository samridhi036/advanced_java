package javaswing;

import javax.swing.*;
import java.awt.*;

public class BorderLayoutDemo {
    JFrame f;
    JButton b1,b2,b3, b4, b5;
    BorderLayoutDemo(){
        f = new JFrame("Grid Layout");
        f.setSize(400,400);
        f.setLayout(new BorderLayout(10,10));
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        b1 = new JButton("Button1");
        b2 = new JButton("Button2");
        b3 = new JButton("Button3");
        b4 = new JButton("Button4");
        b5 = new JButton("Button5");

        f.add(b1, BorderLayout.NORTH);
        f.add(b2, BorderLayout.SOUTH);
        f.add(b3, BorderLayout.EAST);
        f.add(b4, BorderLayout.WEST);
        f.add(b5, BorderLayout.CENTER);

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new BorderLayoutDemo();
    }
}
