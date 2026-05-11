/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  admin
 * Created: Jan 9, 2026
 */
public class RegistrationService {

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
