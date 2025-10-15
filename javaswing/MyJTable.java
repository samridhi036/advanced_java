package javaswing;

import javax.swing.*;
import java.awt.*;

public class MyJTable extends JFrame {
    String[] col = {"Food", "Price"};
    MyJTable(){
        String data[][] = {{"C-Mo:Mo","120"},{"Fry Mo:Mo","110"},{"Steam Mo:Mo","100"},{"Pakoda","70"}};
        JTable tbl = new JTable(data,col);
        JScrollPane sp = new JScrollPane(tbl);
        add(sp);

        setLayout(new FlowLayout());
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        new MyJTable();
    }
}
