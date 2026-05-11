/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Student;

/**
 *
 * @author admin
 */
public class Student {
   private String id;
    private String name;
    private List<String> completedCourses;

    public Student(String id, String name, List<String> completedCourses) {
        this.id = id;
        this.name = name;
        this.completedCourses = completedCourses;
    }

    public boolean hasCompleted(String courseCode) {
        return completedCourses.contains(courseCode);
    }
}
