package javaswing;

import java.awt.*;
import javax.swing.*;

public class Jframe1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My Frame");
        JPanel panel = new JPanel();
        JLabel lbl = new JLabel("This is new label");
        JButton btn = new JButton();
        btn.setText("click me!");

        panel.add(lbl);
        panel.add(btn);
        frame.add(panel);
        frame.setVisible(true);
        frame.setSize(800,800);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
