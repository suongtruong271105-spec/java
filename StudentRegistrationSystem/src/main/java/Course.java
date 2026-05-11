/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Course {
     private String code;
    private String title;
    private int capacity;
    private int enrolledCount;
    private List<String> prerequisites;

    public Course(String code, String title, int capacity,
                  int enrolledCount, List<String> prerequisites) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.enrolledCount = enrolledCount;
        this.prerequisites = prerequisites;
    }

    public boolean hasAvailableSlot() {
        return enrolledCount < capacity;
    }

    public List<String> getPrerequisites() {
        return prerequisites;
    }

    public void enroll() {
        enrolledCount++;
    }
}
