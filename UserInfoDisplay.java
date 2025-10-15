import java.sql.*;

public class UserInfoDisplay {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/citizen", "root", "");
            Statement stmt = conn.createStatement();

            String query = "SELECT Reg_no, Name, Address, Phone_no FROM Users";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                int regNo = rs.getInt("Reg_no");
                String name = rs.getString("Name");
                String address = rs.getString("Address");
                String phone = rs.getString("Phone_no");

                System.out.println("Reg_no: " + regNo);
                System.out.println("Name: " + name);
                System.out.println("Address: " + address);
                System.out.println("Phone_no: " + phone);
                System.out.println("---------------------------");
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
