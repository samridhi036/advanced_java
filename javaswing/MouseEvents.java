package javaswing;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.*;
import javax.swing.*;

public class MouseEvents extends JFrame implements MouseListener {

    static JLabel l1, l2, l3;

    public static void main(String[] args) {
        JFrame f1 = new JFrame("Mouse Event");
        f1.setSize(400,400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLocationRelativeTo(null);
        f1.setLayout(new GridLayout(3,1,15,15));

        MouseEvents m = new MouseEvents();
        f1.addMouseListener(m);

        l1 = new JLabel("no event 1: ");
        l2 = new JLabel("no event 2: ");
        l3 = new JLabel("no event 3: ");

        f1.add(l1);
        f1.add(l2);
        f1.add(l3);

        f1.setVisible(true);
    }
    public void mousePressed(MouseEvent e){
        l1.setText("mouse pressed at point " + e.getX() + "," + e.getY());
    }
    public void mouseReleased(MouseEvent e){
        l1.setText("mouse released at point " + e.getX() + "," + e.getY());
    }
    public void mouseEntered(MouseEvent e){
        l2.setText("mouse entered at point " + e.getX() + "," + e.getY());
    }
    public void mouseExited(MouseEvent e){
        l2.setText("mouse exited at point " + e.getX() + "," + e.getY());
    }
    public void mouseClicked(MouseEvent e){
        l3.setText("mouse clicked at point: " + e.getX() + "," + e.getY() + " mouse clicked times: "+e.getClickCount());
    }

}
