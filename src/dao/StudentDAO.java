package dao;

import config.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public void addStudent(Student student) {

        try {

            Connection connection = DBConnection.getConnection();

            String query =
                    "INSERT INTO students(name, age, course) VALUES(?, ?, ?)";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());

            ps.executeUpdate();

            System.out.println("model.Student Added Successfully!");

            connection.close();

        } catch (Exception e) {

            System.out.println(e);

        }
    }
    public void viewStudents() {

        try {

            Connection connection = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Course: " + rs.getString("course"));

                System.out.println("----------------------");
            }

            connection.close();

        } catch (Exception e) {

            System.out.println(e);

        }
    }
    public void searchStudentById(int studentId) {

        try {

            Connection connection = DBConnection.getConnection();

            String query = "SELECT * FROM students WHERE id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Course: " + rs.getString("course"));

            } else {

                System.out.println("model.Student Not Found!");

            }

            connection.close();

        } catch (Exception e) {

            System.out.println(e);

        }
    }
    public void updateStudent(int id, String newCourse) {

        try {

            Connection connection = DBConnection.getConnection();

            String query =
                    "UPDATE students SET course = ? WHERE id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, newCourse);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("model.Student Updated Successfully!");

            } else {

                System.out.println("model.Student Not Found!");

            }

            connection.close();

        } catch (Exception e) {

            System.out.println(e);

        }
    }
    public void deleteStudent(int id) {

        try {

            Connection connection = DBConnection.getConnection();

            String query =
                    "DELETE FROM students WHERE id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("model.Student Deleted Successfully!");

            } else {

                System.out.println("model.Student Not Found!");

            }

            connection.close();

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}