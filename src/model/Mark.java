package model;

public class Mark {

    private int markId;
    private int studentId;
    private int courseId;
    private String subject;
    private int marks;

    public Mark() {
    }

    public Mark(int markId, int studentId, int courseId, String subject, int marks) {
        this.markId = markId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.subject = subject;
        this.marks = marks;
    }

    public int getMarkId() {
        return markId;
    }

    public void setMarkId(int markId) {
        this.markId = markId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
