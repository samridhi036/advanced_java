package javaswing;

import javax.swing.*;
import java.awt.*;

public class MyComboBox extends JFrame {
    String faculty[] = {"BCA", "BBA", "BBS", "BSW", "BIT"};
    MyComboBox(){
        JComboBox<String> cb = new JComboBox<>(faculty);
        add(cb);
        setLayout(new FlowLayout());
        setSize(500,500);;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new MyComboBox();
    }
}
