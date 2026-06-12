package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static String url = "jdbc:mysql://localhost:3306/student_management";
    static String username = "root";
    static String password = "PDr@o1432";

    public static Connection getConnection() {

        try {
            Connection connection =
                    DriverManager.getConnection(url, username, password);

            return connection;

        } catch (Exception e) {
            System.out.println(e);
        }

        return null;
    }
}