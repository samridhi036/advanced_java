package javaswing;

import javax.swing.*;

public class Dialog {
    public static void main(String[] args) {
        JFrame frame = new JFrame("main window");
        JOptionPane.showMessageDialog(frame,"The bomb is going to be blast","Error",JOptionPane.ERROR_MESSAGE);
        frame.setSize(500,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}
