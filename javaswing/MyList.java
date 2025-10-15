package javaswing;

import javax.swing.*;
import java.awt.*;

public class MyList extends JFrame {
    String newlist[] = {"L.G.","Samsung","Sony","Xiaomi","Apple","Microsoft"};
    MyList(){
        JList list = new JList(newlist);
        list.setSelectedIndex(0);
        add(list);
        setLayout(new FlowLayout());
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new MyList();
    }
}
