package main;

import java.sql.Connection;
import java.util.Scanner;

import database.DBConnection;
import service.CourseService;
import service.EnrollmentService;
import service.StudentService;
import service.AttendanceService;
import service.MarkService;
import service.ResultService;

public class Main {

    public static void main(String[] args) {
    	
    	MarkService markService = new MarkService();
    	AttendanceService attendanceService = new AttendanceService();
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        ResultService resultService = new ResultService();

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

            System.out.println("\n========== Course Management ==========");
            System.out.println("6. Add Course");
            System.out.println("7. View Courses");
            System.out.println("8. Search Course");
            System.out.println("9. Update Course");
            System.out.println("10. Delete Course");

            System.out.println("\n========== Enrollment ==========");
            System.out.println("11. Enroll Student");

            System.out.println("\n12. Exit");

            System.out.print("\nEnter Your Choice : ");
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
                courseService.addCourse();
                break;

            case 7:
                courseService.viewCourses();
                break;

            case 8:
                courseService.searchCourse();
                break;

            case 9:
                courseService.updateCourse();
                break;

            case 10:
                courseService.deleteCourse();
                break;

            case 11:
                enrollmentService.enrollStudent();
                break;

            case 12:
                attendanceService.markAttendance();
                break;

            case 13:
                attendanceService.viewAttendance();
                break;

            case 14:
                attendanceService.updateAttendance();
                break;

            case 15:
                attendanceService.deleteAttendance();
                break;

            case 16:
                markService.enterMarks();
                break;

            case 17:
                markService.viewMarks();
                break;

            case 18:
                markService.updateMarks();
                break;

            case 19:
                markService.deleteMarks();
                break;

            case 20:
                resultService.generateResult();
                break;

            case 21:
                System.out.println("Thank You...");
                sc.close();
                System.exit(0);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
}