import java.sql.*;

public class MovieDBOperations {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/citizen", "root", "");
            Statement stmt = conn.createStatement();

            System.out.println("Inserting records...");
            String insertSQL1 = "INSERT INTO MOVIE (id, title, genre) VALUES (1, 'Jatra', 'Cultural'),(2, 'Boksi ko Ghar', 'Horror'),(3, 'Muna Madan', 'Tragedy')";
            stmt.executeUpdate(insertSQL1);

            System.out.println("Inserted 3 records successfully!");

            System.out.println("Updating genre for movie 'Jatra'...");
            String updateSQL = "UPDATE MOVIE SET genre = 'Comedy' WHERE title = 'Jatra'";
            PreparedStatement pstmt = conn.prepareStatement(updateSQL);

            int rowsUpdated = pstmt.executeUpdate();
            System.out.println("Rows updated: " + rowsUpdated);
            pstmt.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
