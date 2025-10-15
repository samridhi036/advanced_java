import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorButtonExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Color Button Example");
        frame.setLayout(new FlowLayout());

        JButton redButton = new JButton("RED");
        JButton blueButton = new JButton("BLUE");
        JButton greenButton = new JButton("GREEN");

        redButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                redButton.setForeground(Color.RED);
            }
        });

        blueButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                blueButton.setForeground(Color.BLUE);
            }
        });

        greenButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                greenButton.setForeground(Color.GREEN);
            }
        });

        frame.add(redButton);
        frame.add(blueButton);
        frame.add(greenButton);

        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
