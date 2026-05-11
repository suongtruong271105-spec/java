/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class RegistrationRepository {
    private RegistrationRepository repository;

    public RegistrationService(RegistrationRepository repository) {
        this.repository = repository;
    }

    public boolean register(Student student, Course course) {
        if (!course.hasAvailableSlot()) {
            return false;
        }

        for (String prereq : course.getPrerequisites()) {
            if (!student.hasCompleted(prereq)) {
                return false;
            }
        }

        course.enroll();
        repository.saveRegistration(student, course);
        return true;
    }
}
