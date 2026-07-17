package service;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.Scanner;

import database.DBConnection;

public class EnrollmentService {

    Scanner sc = new Scanner(System.in);

    public void enrollStudent() {

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();
            sc.nextLine();

            String sql = "INSERT INTO enrollments(student_id,course_id,enrollment_date) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setDate(3, new Date(System.currentTimeMillis()));

            int rows = ps.executeUpdate();

            if(rows > 0) {

                con.commit();

                System.out.println("Student Enrolled Successfully");

            } else {

                con.rollback();

                System.out.println("Enrollment Failed");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            try {

                if(con != null) {
                    con.rollback();
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }
}
