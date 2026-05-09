/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author windows
 */

    import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // ArrayList to store students
        ArrayList<Student> students = new ArrayList<>();

        // Create Student object 1
        Student student1 = new Student("Ahmed", 20, 101);
        student1.addGrade(85);
        student1.addGrade(90);
        student1.addGrade(80);

        // Create Student object 2
        Student student2 = new Student("Sara", 19, 102);
        student2.addGrade(95);
        student2.addGrade(88);
        student2.addGrade(92);

        // Create GraduateStudent object 1
        GraduateStudent gradStudent1 = new GraduateStudent(
                "Mohammed",
                24,
                201,
                "Artificial Intelligence"
        );
        gradStudent1.addGrade(90);
        gradStudent1.addGrade(87);
        gradStudent1.addGrade(93);

        // Create GraduateStudent object 2
        GraduateStudent gradStudent2 = new GraduateStudent(
                "Lina",
                25,
                202,
                "Web Security"
        );
        gradStudent2.addGrade(98);
        gradStudent2.addGrade(96);
        gradStudent2.addGrade(94);

        // Store Student and GraduateStudent objects in the same ArrayList
        students.add(student1);
        students.add(student2);
        students.add(gradStudent1);
        students.add(gradStudent2);

        // Display all students
        for (Student student : students) {
            student.displayInfo();
            System.out.println("-------------------------");
        }
    }
}

