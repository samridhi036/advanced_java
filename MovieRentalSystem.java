import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MovieRentalSystem extends JFrame {
    private JTextField idField, titleField, genreField, languageField, lengthField;
    private JButton okButton;

    public MovieRentalSystem() {
        setTitle("Movie Rental System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        panel.add(new JLabel("ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Title:"));
        titleField = new JTextField();
        panel.add(titleField);

        panel.add(new JLabel("Genre:"));
        genreField = new JTextField();
        panel.add(genreField);

        panel.add(new JLabel("Language:"));
        languageField = new JTextField();
        panel.add(languageField);

        panel.add(new JLabel("Length (minutes):"));
        lengthField = new JTextField();
        panel.add(lengthField);

        okButton = new JButton("OK");
        panel.add(okButton);

        add(panel);

        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                insertMovie();
            }
        });
    }

    private void insertMovie() {
        int id = Integer.parseInt(idField.getText());
        String title = titleField.getText();
        String genre = genreField.getText();
        String language = languageField.getText();
        int length = Integer.parseInt(lengthField.getText());

        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/MRS", "root", "");

            String sql = "INSERT INTO Movie (id, Title, Genre, Language, Length) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);
            stmt.setString(2, title);
            stmt.setString(3, genre);
            stmt.setString(4, language);
            stmt.setInt(5, length);

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Movie added successfully!");

            idField.setText("");
            titleField.setText("");
            genreField.setText("");
            languageField.setText("");
            lengthField.setText("");

            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MovieRentalSystem().setVisible(true);
        });
    }
}
