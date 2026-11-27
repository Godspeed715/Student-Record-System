package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        String db_uri = "jdbc:sqlite:students.db";
        Scanner s = new Scanner(System.in);

        String createTable = """
            CREATE TABLE IF NOT EXISTS students(
                student_id INTEGER PRIMARY KEY,
                first_name TEXT NOT NULL,
                last_name TEXT NOT NULL,
                matric_no TEXT NOT NULL,
                department TEXT NOT NULL
            )
        """;

        Connection conn = DriverManager.getConnection(db_uri);

        Statement stmt = conn.createStatement();

        stmt.executeUpdate(createTable);
        while(true){
            System.out.println("This is a student management system built with an sqlite database.\nIt has the following functions (Pick between 1 to 6).\n1. Register New Student\n2. Display all registered students\n3. Search for a student with matric_no\n4. Update a student's department\n5. Delete a student record\n6. Exit");
            System.out.println("Enter your choice: ");
            int choice = s.nextInt();
            switch (choice){
                case 1: db_functions.registerStudent(conn);
                    break;
                case 2: db_functions.displayStudents(conn);
                    break;
                case 3: db_functions.searchForStudent(conn);
                    break;
                case 4: db_functions.updateStudentDepartment(conn);
                    break;
                case 5: db_functions.deleteStudent(conn);
                    break;
                default: System.out.println("Thank you for using the system.\nBye bye!");
                    return;
            }
        }
    }
}
