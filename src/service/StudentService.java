package service;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import database.DBConnection;

public class StudentService {

    Scanner sc = new Scanner(System.in);

    public void addStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Department : ");
            String department = sc.nextLine();

            System.out.print("Enter Marks : ");
            int marks = sc.nextInt();
            sc.nextLine();

            String sql = "INSERT INTO students(student_name, department, marks) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, marks);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully");
            } else {
                System.out.println("Failed to Add Student");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== Student List ==========");

            while (rs.next()) {

                System.out.println("Student ID : " + rs.getInt("student_id"));
                System.out.println("Name       : " + rs.getString("student_name"));
                System.out.println("Department : " + rs.getString("department"));
                System.out.println("Marks      : " + rs.getInt("marks"));
                System.out.println("--------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void searchStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();
            sc.nextLine();

            String sql = "SELECT * FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== Student Details ==========");

                System.out.println("Student ID : " + rs.getInt("student_id"));
                System.out.println("Name       : " + rs.getString("student_name"));
                System.out.println("Department : " + rs.getString("department"));
                System.out.println("Marks      : " + rs.getInt("marks"));

            } else {

                System.out.println("Student Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateStudent() {
    	
    

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();
            sc.nextLine();
 
            String checkSql = "SELECT * FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(checkSql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Student Not Found");
                return;
            }
            
            System.out.print("Enter New Student Name : ");
            String name = sc.nextLine();

            System.out.print("Enter New Department : ");
            String department = sc.nextLine();

            System.out.print("Enter New Marks : ");
            int marks = sc.nextInt();
            sc.nextLine();
            
            String updateSql = "UPDATE students SET student_name = ?, department = ?, marks = ? WHERE student_id = ?";
            PreparedStatement ps1 = con.prepareStatement(updateSql);
            ps1.setString(1, name);
            ps1.setString(2, department);
            ps1.setInt(3, marks);
            ps1.setInt(4, studentId);
            
            int rows = ps1.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Failed to Update Student");
            }
            rs.close();
            ps.close();
            ps1.close();
            con.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        } 
    }
    
    public void deleteStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();
            sc.nextLine();
            String checkSql = "SELECT * FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(checkSql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Student Not Found");
                return;
            }
            String deleteSql = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps1 = con.prepareStatement(deleteSql);

            ps1.setInt(1, studentId);

            int rows = ps1.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Failed to Delete Student");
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