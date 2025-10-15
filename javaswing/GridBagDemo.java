package javaswing;

import javax.swing.*;
import java.awt.*;

public class GridBagDemo {
    JFrame f;
    JButton b1, b2, b3, b4, b5, b6, b7, b8;

    GridBagDemo(){
         f = new JFrame();
         f.setSize(300,300);
         f.setLocationRelativeTo(null);
         f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GridBagLayout g1 = new GridBagLayout();
        f.setLayout(g1);
        GridBagConstraints gbc = new GridBagConstraints();

        b1 = new JButton("button 1");
        gbc.gridx = 0;
        gbc.gridy = 0;
        g1.setConstraints(b1, gbc);
        f.add(b1);

        b1 = new JButton("button 1");
        gbc.gridx = 1;
        gbc.gridy = 0;
        g1.setConstraints(b1, gbc);
        f.add(b1);

        b1 = new JButton("button 1");
        gbc.gridx = 2;
        gbc.gridy = 0;
        g1.setConstraints(b1, gbc);
        f.add(b1);
    }
}
