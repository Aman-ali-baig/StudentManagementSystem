package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DBConnection;

public class ResultService {

    Scanner sc = new Scanner(System.in);

    public void generateResult() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();
            sc.nextLine();

            String sql =
                    "SELECT s.student_name, c.course_name, " +
                    "m.subject, m.marks, " +
                    "a.status " +
                    "FROM students s " +
                    "JOIN enrollments e ON s.student_id = e.student_id " +
                    "JOIN courses c ON e.course_id = c.course_id " +
                    "LEFT JOIN marks m ON s.student_id = m.student_id AND c.course_id = m.course_id " +
                    "LEFT JOIN attendance a ON s.student_id = a.student_id AND c.course_id = a.course_id " +
                    "WHERE s.student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== Student Result ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                int marks = rs.getInt("marks");

                String result = (marks >= 35) ? "PASS" : "FAIL";

                System.out.println("Student Name : " + rs.getString("student_name"));
                System.out.println("Course       : " + rs.getString("course_name"));
                System.out.println("Subject      : " + rs.getString("subject"));
                System.out.println("Marks        : " + marks);
                System.out.println("Attendance   : " + rs.getString("status"));
                System.out.println("Result       : " + result);
                System.out.println("---------------------------------------");
            }

            if (!found) {
                System.out.println("No Result Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
