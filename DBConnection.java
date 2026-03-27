import java.sql.*;

public class DBConnection {
    static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    static final String USER = "root";
    static String PASSWORD; // must be static

    public static void setPassword(String pass) {
        PASSWORD = pass;
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}