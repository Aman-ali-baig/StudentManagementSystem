package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DBConnection;

public class CourseService {

    Scanner sc = new Scanner(System.in);

    public void addCourse() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Course Name : ");
            String courseName = sc.nextLine();

            System.out.print("Enter Duration : ");
            String duration = sc.nextLine();

            System.out.print("Enter Fee : ");
            double fee = sc.nextDouble();
            sc.nextLine();

            String sql = "INSERT INTO courses(course_name,duration,fee) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, courseName);
            ps.setString(2, duration);
            ps.setDouble(3, fee);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Course Added Successfully");
            } else {
                System.out.println("Failed To Add Course");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCourses() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM courses";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== Course List ==========");

            while(rs.next()) {

                System.out.println("Course ID   : " + rs.getInt("course_id"));
                System.out.println("Course Name : " + rs.getString("course_name"));
                System.out.println("Duration    : " + rs.getString("duration"));
                System.out.println("Fee         : " + rs.getDouble("fee"));
                System.out.println("--------------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchCourse() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();
            sc.nextLine();

            String sql = "SELECT * FROM courses WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, courseId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("\n========== Course Details ==========");

                System.out.println("Course ID   : " + rs.getInt("course_id"));
                System.out.println("Course Name : " + rs.getString("course_name"));
                System.out.println("Duration    : " + rs.getString("duration"));
                System.out.println("Fee         : " + rs.getDouble("fee"));

            } else {

                System.out.println("Course Not Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateCourse() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();
            sc.nextLine();

            String checkSql = "SELECT * FROM courses WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(checkSql);

            ps.setInt(1, courseId);

            ResultSet rs = ps.executeQuery();

            if(!rs.next()) {

                System.out.println("Course Not Found");
                return;
            }

            System.out.print("Enter New Course Name : ");
            String courseName = sc.nextLine();

            System.out.print("Enter New Duration : ");
            String duration = sc.nextLine();

            System.out.print("Enter New Fee : ");
            double fee = sc.nextDouble();
            sc.nextLine();

            String updateSql = "UPDATE courses SET course_name=?, duration=?, fee=? WHERE course_id=?";

            PreparedStatement ps1 = con.prepareStatement(updateSql);

            ps1.setString(1, courseName);
            ps1.setString(2, duration);
            ps1.setDouble(3, fee);
            ps1.setInt(4, courseId);

            int rows = ps1.executeUpdate();

            if(rows > 0) {
                System.out.println("Course Updated Successfully");
            } else {
                System.out.println("Failed To Update Course");
            }

            rs.close();
            ps.close();
            ps1.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCourse() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();
            sc.nextLine();

            String checkSql = "SELECT * FROM courses WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(checkSql);

            ps.setInt(1, courseId);

            ResultSet rs = ps.executeQuery();

            if(!rs.next()) {

                System.out.println("Course Not Found");
                return;
            }

            String deleteSql = "DELETE FROM courses WHERE course_id=?";

            PreparedStatement ps1 = con.prepareStatement(deleteSql);

            ps1.setInt(1, courseId);

            int rows = ps1.executeUpdate();

            if(rows > 0) {
                System.out.println("Course Deleted Successfully");
            } else {
                System.out.println("Failed To Delete Course");
            }

            rs.close();
            ps.close();
            ps1.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}