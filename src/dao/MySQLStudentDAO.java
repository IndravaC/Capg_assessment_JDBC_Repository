package dao;

import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySQLStudentDAO implements StudentDAO {

    @Override
    public void addStudent(Student student) throws Exception {

        String query = "INSERT INTO student(name,email,age,mobile) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getMobile());

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");
        }
    }

    @Override
    public List<Student> viewAllStudents() throws Exception {

        List<Student> list = new ArrayList<>();
        String query = "SELECT * FROM student";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("mobile")
                );
                list.add(s);
            }
        }
        return list;
    }

    @Override
    public void deleteStudent(int id) throws Exception {

        String query = "DELETE FROM student WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Deleted Successfully!");
        }
    }

    @Override
    public void updateStudent(Student student) throws Exception {

        String query = "UPDATE student SET name=?, email=?, age=?, mobile=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getMobile());
            ps.setInt(5, student.getId());

            ps.executeUpdate();
            System.out.println("Student Updated Successfully!");
        }
    }
}

