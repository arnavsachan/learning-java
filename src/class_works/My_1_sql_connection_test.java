package class_works;

import java.sql.Connection;
import java.sql.DriverManager;

public class My_1_sql_connection_test {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_oops";
        String username = "root";
        String password = "Arnav@0509";

        try {
            Connection connection = DriverManager.getConnection(
                    url,
                    username,
                    password
            );

            System.out.println("MySQL Connected Successfully!");

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}