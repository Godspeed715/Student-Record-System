package org.example;

import java.sql.*;
import java.util.Scanner;

public class db_functions {
    static void registerStudent(Connection conn) throws SQLException {
        String insertStudent = """
            INSERT INTO students
            VALUES (?,?,?,?,?)
        """;
        PreparedStatement pstmt = conn.prepareStatement(insertStudent);

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the student's id: ");
        int student_id = Integer.parseInt(s.nextLine());
        System.out.println("Enter the student's first name: ");
        String first_name = s.nextLine();
        System.out.println("Enter the student's last name: ");
        String last_name = s.nextLine();
        System.out.println("Enter the student's matric no: ");
        String matric_no = s.nextLine();
        System.out.println("Enter the student's department: ");
        String department = s.nextLine();

        pstmt.setInt(1, student_id);
        pstmt.setString(2, first_name);
        pstmt.setString(3, last_name);
        pstmt.setString(4, matric_no);
        pstmt.setString(5, department);

        pstmt.executeUpdate();

        System.out.println("\nStudent Successfully Registered !\n");
    }

    static void displayStudents(Connection conn) throws SQLException{
        String selectQuery = "SELECT * FROM students";

        Statement stmt = conn.createStatement();

        ResultSet rs = stmt.executeQuery(selectQuery);

        System.out.println("\n--------------------Student Records-----------------------");
        while(rs.next()) {
            int student_id = rs.getInt("student_id");
            String first_name = rs.getString("first_name");
            String last_name = rs.getString("last_name");
            String matric_no = rs.getString("matric_no");
            String department = rs.getString("department");

            System.out.printf("%d %s %s %s %s\n", student_id, first_name, last_name, matric_no, department);
        }
        System.out.println();
    }

    static void searchForStudent(Connection conn) throws SQLException{
        Scanner s = new Scanner(System.in);
        String searchQuery = "SELECT * FROM students WHERE matric_no LIKE LOWER(?)";
        PreparedStatement pstmt = conn.prepareStatement(searchQuery);

        System.out.println("Enter the student's matric no: ");
        String matric_no = s.nextLine();

        pstmt.setString(1, matric_no);
        ResultSet rs = pstmt.executeQuery();

        while(rs.next()){
            int student_id = rs.getInt("student_id");
            String first_name = rs.getString("first_name");
            String last_name = rs.getString("last_name");
            matric_no = rs.getString("matric_no");
            String department = rs.getString("department");

            System.out.printf("%d %s %s %s %s\n\n", student_id, first_name, last_name, matric_no, department);
        }
    }

    static void updateStudentDepartment(Connection conn) throws SQLException{
        Scanner s = new Scanner(System.in);
        String searchQuery = "UPDATE students SET department = ? WHERE matric_no = ?";
        PreparedStatement pstmt = conn.prepareStatement(searchQuery);

        System.out.println("Enter the student's matric no: ");
        String matric_no = s.nextLine();
        System.out.println("Enter the student's new department: ");
        String department = s.nextLine();

        pstmt.setString(1, department);
        pstmt.setString(2, matric_no);
        int rowsAffected = pstmt.executeUpdate();

        if(rowsAffected >0)
            System.out.println("\nSuccessfully changed student's department to " + department+".\n");
        else
            System.out.println("\nNo student with matric no '"+ matric_no+ "' was found in the records.\n");
    }

    static void deleteStudent(Connection conn) throws SQLException{
        Scanner s = new Scanner(System.in);
        String searchQuery = "DELETE FROM students WHERE matric_no = ?";
        PreparedStatement pstmt = conn.prepareStatement(searchQuery);

        System.out.println("Enter the student's matric no: ");
        String matric_no = s.nextLine();

        pstmt.setString(1, matric_no);
        int rowsAffected = pstmt.executeUpdate();


        if(rowsAffected >0)
            System.out.println("\nSuccessfully deleted student record with matric_no: " + matric_no +".\n");
        else
            System.out.println("\nNo student with matric no '"+ matric_no+ "' was found in the records.\n");

    }
}