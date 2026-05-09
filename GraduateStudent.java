/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author windows
 */

    public class GraduateStudent extends Student {
    private String researchTitle;

    // Constructor
    public GraduateStudent(String name, int age, int studentId, String researchTitle) {
        super(name, age, studentId);
        this.researchTitle = researchTitle;
    }

    // Override displayInfo method
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Research Title: " + researchTitle);
    }
}

