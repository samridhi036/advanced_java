package javaswing;

import java.awt.*;
import javax.swing.*;

public class PanelDemo extends JFrame {
    static JFrame f;
    static JLabel lbl;
    static JButton b1, b2, b3;

    public static void main(String[] args) {
        f = new JFrame("Panel");
        lbl = new JLabel("Panel label");
        b1 = new JButton("signin");
        b2 = new JButton("login");
        b3 = new JButton("register");
        JPanel p = new JPanel();
        p.add(lbl);
        p.add(b1);
        p.add(b2);
        p.add(b3);

        p.setBackground(Color.green);

        f.add(p);
        f.setSize(600,600);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
