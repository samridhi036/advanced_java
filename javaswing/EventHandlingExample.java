package javaswing;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;
import javax.swing.*;

public class EventHandlingExample implements ActionListener{
    JFrame f1;
    JButton b1, b2;
    JLabel l1, l2 , l3;
    JTextField t1,t2,t3;

    EventHandlingExample(){
        f1 = new JFrame("Event Handling");
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(new GridLayout(4,2,20,20));
        f1.setLocationRelativeTo(null);
        f1.setSize(400,400);

        l1 = new JLabel("num 1");
        l2 = new JLabel("num 2");
        l3 = new JLabel("Result");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();
        t3.setEditable(false);

        b1 = new JButton("add");
        b2 = new JButton("subtract");

        f1.add(l1);
        f1.add(t1);
        f1.add(l2);
        f1.add(t2);
        f1.add(l3);
        f1.add(t3);
        f1.add(b1);
        f1.add(b2);

        f1.setVisible(true);

        b1.addActionListener(this);
        b2.addActionListener(this);
    }

    public static void main(String[] args) {
        new EventHandlingExample();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int a, b, c;

        a = Integer.parseInt(t1.getText());
        b = Integer.parseInt(t2.getText());

        if(e.getSource() == b1){
            c = a + b;
        } else if (e.getSource() == b2) {
            c = a - b;
        }
        else {
            c = 0;
        }
        t3.setText(String.valueOf(c));
    }
}
