import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseSumDiff extends JFrame implements MouseListener {
    JTextField t1, t2;
    JLabel result;

    public MouseSumDiff() {
        setTitle("Sum and Difference Calculator");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        t1 = new JTextField(10);
        t2 = new JTextField(10);

        result = new JLabel("Result will appear here");

        add(new JLabel("Number 1:"));
        add(t1);
        add(new JLabel("Number 2:"));
        add(t2);
        add(result);

        addMouseListener(this);

        setVisible(true);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        try {
            int num1 = Integer.parseInt(t1.getText());
            int num2 = Integer.parseInt(t2.getText());
            int sum = num1 + num2;
            result.setText("Sum: " + sum);
        } catch (NumberFormatException ex) {
            result.setText("Enter valid numbers");
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        try {
            int num1 = Integer.parseInt(t1.getText());
            int num2 = Integer.parseInt(t2.getText());
            int diff = num1 - num2;
            result.setText("Difference: " + diff);
        } catch (NumberFormatException ex) {
            result.setText("Enter valid numbers");
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }
    @Override
    public void mouseEntered(MouseEvent e) {

    }
    @Override
    public void mouseExited(MouseEvent e) {

    }
    public static void main(String[] args) {
        new MouseSumDiff();
    }
}
