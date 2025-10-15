import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TeacherForm extends JFrame {

    // Components
    JTextField txtID, txtName, txtAddress, txtPhone;
    JButton btnLogin;

    public TeacherForm() {
        setTitle("Teacher Information");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Teacher ID:"));
        txtID = new JTextField();
        add(txtID);

        add(new JLabel("Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Address:"));
        txtAddress = new JTextField();
        add(txtAddress);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        add(txtPhone);

        btnLogin = new JButton("Login");
        add(btnLogin);

        add(new JLabel());

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                insertTeacher();
            }
        });

        setVisible(true);
    }

    private void insertTeacher() {
        String id = txtID.getText();
        String name = txtName.getText();
        String address = txtAddress.getText();
        String phone = txtPhone.getText();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/citizen", "root", ""
            );

            String sql = "INSERT INTO teacher (tchID, tchName, tchAddress, tchPhone) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            stmt.setString(2, name);
            stmt.setString(3, address);
            stmt.setString(4, phone);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Teacher added successfully!");
            }
            stmt.close();
            conn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    public static void main(String[] args) {
        new TeacherForm();
    }
}
