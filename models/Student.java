
package models;

public class Student extends Person {

    private String department;
    private double cgpa;

    public Student(int id, String name, int age, String department, double cgpa) {
        super(id, name, age);
        this.department = department;
        this.cgpa = cgpa;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + department);
        System.out.println("CGPA: " + cgpa);
    }
}
