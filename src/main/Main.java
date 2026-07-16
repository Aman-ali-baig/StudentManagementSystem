package main;

import java.sql.Connection;
import java.util.Scanner;

import database.DBConnection;
import service.StudentService;

public class Main {

    public static void main(String[] args) {

        StudentService studentService = new StudentService();

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Database Connected Successfully");
            try {
                con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Connection Failed");
            return;
        }

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== Student Management System ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                studentService.addStudent();
                break;

            case 2:
                studentService.viewStudents();
                break;

            case 3:
                studentService.searchStudent();
                break;

            case 4:
                studentService.updateStudent();
                break;
                
            case 5:
                studentService.deleteStudent();
                break;

            case 6:
                System.out.println("Thank You");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
   
}


