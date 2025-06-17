package dao;

import db.DBConnection;
import models.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    public static int addStudent(Student student) throws SQLException {
        String query = "INSERT INTO students (name, age, email) VALUES (?, ?, ?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);) {
            stmt.setString(1, student.getName());
            stmt.setInt(2, student.getAge());
            stmt.setString(3, student.getEmail());
            return stmt.executeUpdate();
        }
    }
    public static List<Student> getAllStudents() throws SQLException{
        List<Student> students = new ArrayList<>();
        String query = "SELECT * FROM students";
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)){
            while(rs.next()){
                Student student = new Student(rs.getInt("id"),
                        rs.getString("name"),rs.getInt("age"),rs.getString("email"));
                students.add(student);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return students;
    }

}
