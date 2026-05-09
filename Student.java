/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author windows
 */

    import java.util.ArrayList;

public class Student extends Person {
    protected int studentId;
    protected ArrayList<Integer> grades;

    // Constructor using super
    public Student(String name, int age, int studentId) {
        super(name, age);
        this.studentId = studentId;
        this.grades = new ArrayList<>();
    }

    // Add grade
    public void addGrade(int grade) {
        grades.add(grade);
    }

    // Calculate average
    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0;
        }

        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    // Display student information
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Student ID: " + studentId);
        System.out.println("Grades: " + grades);
        System.out.println("Average: " + calculateAverage());
    }
}

