package tech.codehunt.crud;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    private static final String url = "jdbc:mysql://localhost:3306/maybatch";
    private static final String username = "root";
    private static final String password = "";

    public static Connection getConnection() {

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, username, password);
//            System.out.println("Connection Successful");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }
}
