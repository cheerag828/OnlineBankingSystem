import java.sql.*;

public class DBConnection {

    static final String URL = "jdbc:mysql://localhost:3306/banking";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        }

        catch(Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}