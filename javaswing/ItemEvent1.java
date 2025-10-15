package javaswing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class ItemEvent1 extends JFrame implements ItemListener {
    JFrame f1;
    static JRadioButton b1,b2;
    static JComboBox<String> cb;
    static ButtonGroup bg;

    ItemEvent1(){
        f1 = new JFrame("Item Event");
        f1.setSize(400,400);
        f1.setLocationRelativeTo(null);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(new FlowLayout(FlowLayout.CENTER));

        b1 = new JRadioButton("Male");
        b2 = new JRadioButton("Female");

        bg = new ButtonGroup();
        bg.add(b1);
        bg.add(b2);

        String country[] = {"Nepal", "Sweden", "Greenland", "Iceland", "Thailand"};
        cb = new JComboBox<>(country);

        f1.add(b1);
        f1.add(b2);
        f1.add(cb);
        f1.setVisible(true);

        b1.addItemListener(this);
        b2.addItemListener(this);
        cb.addItemListener(this);
    }
    public static void main(String[] args) {
        new ItemEvent1();
    }
    public void itemStateChanged(ItemEvent e){
        if(e.getSource()==b1 && e.getStateChange()==ItemEvent.SELECTED){
            JOptionPane.showMessageDialog(this, "You are Male");
        }
        else if(e.getSource()==b2 && e.getStateChange()==ItemEvent.SELECTED){
            JOptionPane.showMessageDialog(this, "You are Female");
        }
        else if(e.getSource()==cb && e.getStateChange()==ItemEvent.SELECTED){
            JOptionPane.showMessageDialog(this, "Your country is " + cb.getSelectedItem());
        }
    }
}
