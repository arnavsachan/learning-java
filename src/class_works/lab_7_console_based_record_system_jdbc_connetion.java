package class_works;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class lab_7_console_based_record_system_jdbc_connetion {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Arnav@0509";
        try {
            Connection connection = DriverManager.getConnection(
                    url,
                    username,
                    password
            );

            System.out.println("MySQL Connected Successfully!");

            String sql = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "age INT, " +
                    "course VARCHAR(100)" +
                    ")";

            Statement st = connection.createStatement();

            st.executeUpdate(sql);

            System.out.println("Students table created successfully!");
            System.out.print("Enter student name");
            String name = sc.nextLine();

            System.out.print("Enter student age");
            int age = sc.nextInt();

            sc.nextLine();

            System.out.println("Enter student course");
            String course  = sc.nextLine();

            String sq= "insert into students(name,age,course) values(?,?,?)";

            PreparedStatement  pstmt = connection.prepareStatement(sq);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, course);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

            pstmt.close();
            st.close();
            sc.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    }
