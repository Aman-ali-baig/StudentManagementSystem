package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DBConnection;

public class MarkService {

    Scanner sc = new Scanner(System.in);

    public void enterMarks() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Subject : ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks : ");
            int marks = sc.nextInt();
            sc.nextLine();

            String sql = "INSERT INTO marks(student_id,course_id,subject,marks) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setString(3, subject);
            ps.setInt(4, marks);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Marks Added Successfully");
            } else {
                System.out.println("Failed");
            }

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void viewMarks() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT s.student_name,c.course_name,m.subject,m.marks " +
                "FROM marks m " +
                "JOIN students s ON m.student_id=s.student_id " +
                "JOIN courses c ON m.course_id=c.course_id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== Marks ==========");

            while(rs.next()) {

                System.out.println("Student : " + rs.getString("student_name"));
                System.out.println("Course  : " + rs.getString("course_name"));
                System.out.println("Subject : " + rs.getString("subject"));
                System.out.println("Marks   : " + rs.getInt("marks"));
                System.out.println("------------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateMarks() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Mark ID : ");
            int markId = sc.nextInt();

            System.out.print("Enter New Marks : ");
            int marks = sc.nextInt();

            String sql = "UPDATE marks SET marks=? WHERE mark_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, marks);
            ps.setInt(2, markId);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Marks Updated Successfully");
            else
                System.out.println("Record Not Found");

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    public void deleteMarks() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Mark ID : ");
            int markId = sc.nextInt();

            String sql = "DELETE FROM marks WHERE mark_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, markId);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Marks Deleted Successfully");
            else
                System.out.println("Record Not Found");

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
