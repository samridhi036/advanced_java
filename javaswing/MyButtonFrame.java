package javaswing;

import javax.swing.*;
import java.awt.*;

public class MyButtonFrame extends JFrame {
    MyButtonFrame(){
        JButton b1 = new JButton("button1");
        JButton b2 = new JButton("button2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        setSize(300,300);
        add(b1);
        add(b2);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new MyButtonFrame();
    }
}
