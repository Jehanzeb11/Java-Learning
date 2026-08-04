
import models.Student;
import services.University;

public class Main {

    public static void main(String[] args) {        
        University university = new University();
        Student s1 = new Student(101, "Jehanzeb", 24, "Computer Science", 3.5);
        Student s2 = new Student(102, "Ali", 23, "SE", 3.0);
        Student s3 = new Student(103, "Ahmed", 22, "Social Science", 2.5);
        
        university.addStudent(s1);
        university.addStudent(s2);
        university.addStudent(s3);
        Student s = university.searchStudentById(101);

        university.displayStudents();

        if (s != null) {
            s.displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }
}
