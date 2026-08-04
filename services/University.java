package services;

import java.util.ArrayList;

import models.Student;
import models.Teacher;

public class University {

    private ArrayList<Student> students;
    private ArrayList<Teacher> teachers;

    public University() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("Total Students: " + students.size());
        for (Student student : students) {
            student.displayInfo();
            System.out.println();
        }
    }

    public void displayTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No teachers found.");
            return;
        }
        for (Teacher teacher : teachers) {
            teacher.displayInfo();
            System.out.println();
        }
    }

    public Student searchStudentById(int id) {

        for (Student student : students) {

            System.out.println("Checking student ID: " + student.getId());

            if (student.getId() == id) {
                System.out.println("Found!");
                return student;
            }
        }

        return null;
    }

    public Teacher searchTeacherById(int id) {
        for (Teacher teacher : teachers) {
            if (teacher.getId() == id) {
                return teacher;
            }
        }
        return null; // Return null if teacher not found
    }
}
