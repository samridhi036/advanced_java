package javaswing;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;
import java.awt.*;

public class KeyEvents extends JFrame implements KeyListener{
    JFrame f1;
    JLabel l1;
    JTextField t1;

    KeyEvents(){
        f1 = new JFrame("Key Event");
        f1.setSize(300,300);
        f1.setLayout(new GridLayout(2,1,10,10));
        f1.setLocationRelativeTo(null);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l1 = new JLabel("Email");
        t1 = new JTextField();

        f1.add(l1);
        f1.add(t1);

        f1.setVisible(true);

        t1.addKeyListener(this);
    }

    public void keyPressed(java.awt.event.KeyEvent e){
        l1.setText("key pressed");
    }

    public void keyReleased(java.awt.event.KeyEvent e){
        l1.setText("key released");
    }
    public void keyTyped(java.awt.event.KeyEvent e){
        l1.setText("key typed");
    }


    public static void main(String[] args) {
        new KeyEvents();
    }
}
