package javaswing;

import javax.swing.*;
import java.awt.*;

public class FlowLayoutDemo {
    JFrame f;
    JButton b1,b2,b3,b4,b5,b6,b7;

    FlowLayoutDemo(){
        f = new JFrame("Button Demo");
        f.setSize(400,400);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout(4,15,15));

        b1 = new JButton("Button1");
        b2 = new JButton("Button2");
        b3 = new JButton("Button3");
        b4 = new JButton("Button4");
        b5 = new JButton("Button5");
        b6 = new JButton("Button6");
        b7 = new JButton("Button7");

        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);
        f.add(b5);
        f.add(b6);
        f.add(b7);

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new FlowLayoutDemo();
    }
}
