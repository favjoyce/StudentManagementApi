package com.assignment.Student.Mangement;

public class School {
    private String StudentName;
    private String CourseName;
    private int StudentAge;
    private int TutionFees;

    public School(String studentName, String courseName, int studentAge, int tutionFees) {
        StudentName = studentName;
        CourseName = courseName;
        StudentAge = studentAge;
        TutionFees = tutionFees;
    }

    public School() {
    }

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public String getCourseName() {
        return CourseName;
    }

    public void setCourseName(String courseName) {
        CourseName = courseName;
    }

    public int getStudentAge() {
        return StudentAge;
    }

    public void setStudentAge(int studentAge) {
        StudentAge = studentAge;
    }

    public int getTutionFees() {
        return TutionFees;
    }

    public void setTutionFees(int tutionFees) {
        TutionFees = tutionFees;
    }
}
