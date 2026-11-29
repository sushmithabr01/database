import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/bankdb";
            String username = "root";
            String password = "Admin@123";

            con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }
}