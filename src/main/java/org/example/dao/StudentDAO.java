package org.example.dao;

import org.example.model.Student;
import org.example.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String CREATE_TABLE =
        "CREATE TABLE IF NOT EXISTS students (" +
        "id INT AUTO_INCREMENT PRIMARY KEY, " +
        "name VARCHAR(100) NOT NULL, " +
        "email VARCHAR(100) UNIQUE NOT NULL, " +
        "age INT)";

    private static final String INSERT_STUDENT =
        "INSERT INTO students (name, email, age) VALUES (?, ?, ?)";

    private static final String SELECT_ALL_STUDENTS =
        "SELECT * FROM students";

    private static final String SELECT_STUDENT_BY_ID =
        "SELECT * FROM students WHERE id = ?";

    private static final String UPDATE_STUDENT =
        "UPDATE students SET name = ?, email = ?, age = ? WHERE id = ?";

    private static final String DELETE_STUDENT =
        "DELETE FROM students WHERE id = ?";

    public void createTable() {
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(CREATE_TABLE);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void addStudent(Student student) throws SQLException {
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement(INSERT_STUDENT, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, student.getName());
                pstmt.setString(2, student.getEmail());
                pstmt.setInt(3, student.getAge());
                pstmt.executeUpdate();

                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        student.setId(generatedKeys.getInt(1));
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found", e);
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(SELECT_ALL_STUDENTS)) {
                while (rs.next()) {
                    students.add(extractStudentFromResultSet(rs));
                }
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found", e);
        }
        return students;
    }

    public Student getStudentById(int id) throws SQLException {
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement(SELECT_STUDENT_BY_ID)) {
                pstmt.setInt(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return extractStudentFromResultSet(rs);
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found", e);
        }
        return null;
    }

    public void updateStudent(Student student) throws SQLException {
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement(UPDATE_STUDENT)) {
                pstmt.setString(1, student.getName());
                pstmt.setString(2, student.getEmail());
                pstmt.setInt(3, student.getAge());
                pstmt.setInt(4, student.getId());
                pstmt.executeUpdate();
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found", e);
        }
    }

    public void deleteStudent(int id) throws SQLException {
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement(DELETE_STUDENT)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found", e);
        }
    }

    private Student extractStudentFromResultSet(ResultSet rs) throws SQLException {
        return new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getInt("age")
        );
    }
}
