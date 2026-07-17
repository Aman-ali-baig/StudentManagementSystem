package service;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DBConnection;

public class AttendanceService {

    Scanner sc = new Scanner(System.in);

    public void markAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Status (Present/Absent) : ");
            String status = sc.nextLine();

            String sql = "INSERT INTO attendance(student_id,course_id,attendance_date,status) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setDate(3, new Date(System.currentTimeMillis()));
            ps.setString(4, status);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Attendance Marked Successfully");
            } else {
                System.out.println("Failed");
            }

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT s.student_name,c.course_name,a.attendance_date,a.status " +
                "FROM attendance a " +
                "JOIN students s ON a.student_id=s.student_id " +
                "JOIN courses c ON a.course_id=c.course_id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== Attendance ==========");

            while(rs.next()) {

                System.out.println("Student : " + rs.getString("student_name"));
                System.out.println("Course  : " + rs.getString("course_name"));
                System.out.println("Date    : " + rs.getDate("attendance_date"));
                System.out.println("Status  : " + rs.getString("status"));
                System.out.println("-------------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Attendance ID : ");
            int attendanceId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Status (Present/Absent): ");
            String status = sc.nextLine();

            String sql = "UPDATE attendance SET status=? WHERE attendance_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, attendanceId);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Attendance Updated Successfully");
            else
                System.out.println("Attendance Not Found");

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    public void deleteAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Attendance ID : ");
            int attendanceId = sc.nextInt();

            String sql = "DELETE FROM attendance WHERE attendance_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, attendanceId);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Attendance Deleted Successfully");
            else
                System.out.println("Attendance Not Found");

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
