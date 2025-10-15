import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginForm {
    JFrame frame;
    JTextField userField;
    JPasswordField passField;
    JButton okButton, cancelButton;

    public LoginForm() {
        frame = new JFrame("Login Form");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("User ID:"));
        userField = new JTextField();
        panel.add(userField);

        panel.add(new JLabel("Password:"));
        passField = new JPasswordField();
        panel.add(passField);

        okButton = new JButton("OK");
        cancelButton = new JButton("Cancel");
        panel.add(okButton);
        panel.add(cancelButton);

        frame.add(panel);
        frame.setVisible(true);

        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
        KeyAdapter keyHandler = new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == 'I' || e.getKeyChar() == 'i') {
                    performLogin();
                } else if (e.getKeyChar() == 'C' || e.getKeyChar() == 'c') {
                    clearFields();
                }
            }
        };
        userField.addKeyListener(keyHandler);
        passField.addKeyListener(keyHandler);
    }
    private void performLogin() {
        String uid = userField.getText();
        String password = new String(passField.getPassword());
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/account", "root", "");

            String sql = "SELECT * FROM users WHERE Uid = ? AND Password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, uid);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(frame, "Login successful!");
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials.");
            }
            conn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }
    private void clearFields() {
        userField.setText("");
        passField.setText("");
        userField.requestFocus();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LoginForm();
            }
        });
    }
}
